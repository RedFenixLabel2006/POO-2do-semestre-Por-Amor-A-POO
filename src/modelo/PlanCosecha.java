package modelo;

import utilidades.EstadoPlan;
import utilidades.GestionHuertosException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;


public class PlanCosecha implements Serializable {

    private int id;
    private String nombre;
    private LocalDate inicio;
    private LocalDate finEstimado;
    private LocalDate finReal;
    private double metaKilos;
    private double precioBaseKilo;
    private EstadoPlan estado;

    private Cuartel cuartel;
    private ArrayList<Cuadrilla> cuadrillas = new ArrayList<>();

    public PlanCosecha(int id, String nom, LocalDate ini, LocalDate finEst, double meta, double precio, Cuartel cuartel ) {
        this.id = id;
        this.nombre = nom;
        this.inicio = ini;
        this.finEstimado = finEst;
        this.metaKilos = meta;
        this.precioBaseKilo = precio;
        estado = EstadoPlan.PLANIFICADO;
        this.cuartel = cuartel;
        //dato relcaion this cuartel, borrar la de s
        cuartel.addPlanCosecha(this);
    }

    public int getId() {return id;}

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getInicio() {return inicio;}
    public LocalDate getFinEstimado() {return finEstimado;}
    public LocalDate getFinReal() {return finReal;}
    public void setFinReal(LocalDate finReal) {
        this.finReal = finReal;

    }

    public Cuartel getCuartel(){return cuartel;}
    public double getMetaKilos() {return metaKilos;}
    public void setMetaKilos(double metaKilos) {
        this.metaKilos = metaKilos;
    }

    public double getPrecioBaseKilo() {return precioBaseKilo;}
    public void setPrecioBaseKilo(double precioBaseKilo) {
        this.precioBaseKilo = precioBaseKilo;
    }

    public EstadoPlan getEstado() {return estado;}
    public boolean setEstado(EstadoPlan estado) {

        switch (this.estado) {
            case EstadoPlan.PLANIFICADO:
                if (estado == EstadoPlan.CANCELADO || estado == EstadoPlan.EJECUTANDO) {
                    this.estado=estado;
                    return true;
                }
            case EstadoPlan.EJECUTANDO:
                if (estado == EstadoPlan.CANCELADO || estado == EstadoPlan.CERRADO) {
                    this.estado=estado;
                    return true;
                }
            default:
                return false;
        }

    }

    public double getCumplimientoMeta(){
        if (metaKilos <=0) return 0;
        return cuadrillas.stream().mapToDouble(Cuadrilla::getKilosPesados).sum() *100 /metaKilos;

    }



    public void addCuadrilla(int idCuad, String nomCuadrilla, Supervisor supervisor )throws GestionHuertosException{
        if (findCuadrillaById(idCuad).isPresent()){
            throw new GestionHuertosException("Ya existe una cuadrilla con este id en este plan");
        }
        cuadrillas.add(new Cuadrilla(idCuad, nomCuadrilla, supervisor, this));

    }

    public void addCosechadorToCuadrilla(int idCuad, LocalDate flni, LocalDate fFin, double meta, Cosechador cos)throws GestionHuertosException {

        Cuadrilla c = findCuadrillaById(idCuad).orElseThrow(() -> new GestionHuertosException("No existe cuadrilla con ese id en este plan cosecha"));
        c.addCosechador(flni,fFin,meta,cos);
    }

    public Cuadrilla[] getCuadrillas(){
        if (cuadrillas.isEmpty()) return new Cuadrilla[0];
        return cuadrillas.toArray(new Cuadrilla[0]);


    }

    private Optional<Cuadrilla> findCuadrillaById(int idCuad){
        return cuadrillas.stream().filter(c -> c.getId() == idCuad).findFirst();

    }


}
