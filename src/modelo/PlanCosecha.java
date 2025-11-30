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
        double kilostotales = 0;
        for (Cuadrilla cuad : cuadrillas) {
            kilostotales += cuad.getKilosPesados();
        }
        return ((kilostotales*100)/metaKilos);
    }



    public void addCuadrilla(int idCuad, String nomCuadrilla, Supervisor supervisor )throws GestionHuertosException{
        if (findCuadrillaById(idCuad).isPresent()){
            throw new GestionHuertosException("Ya existe una cuadrilla con este nombre en este plan");
        }
        Cuadrilla nuevaCuadrilla = new Cuadrilla(idCuad, nomCuadrilla, supervisor, this);
        supervisor.setCuadrilla(nuevaCuadrilla);
        cuadrillas.add(nuevaCuadrilla);
    }

    public void addCosechadorToCuadrilla(int idCuad, LocalDate flni, LocalDate fFin, double meta, Cosechador cos)throws GestionHuertosException {

        Cuadrilla c = findCuadrillaById(idCuad).orElseThrow(() -> new GestionHuertosException("No existe cuadrilla con ese id en este plan cosecha"));
        c.addCosechador(flni,fFin,meta,cos);
    }

    public Cuadrilla[] getCuadrillas(){
        if (cuadrillas != null){
            return cuadrillas.toArray(new Cuadrilla[cuadrillas.size()]);
        } else {
            return new Cuadrilla[0];
        }

    }

    private Optional<Cuadrilla> findCuadrillaById(int idCuad){
        for (Cuadrilla cuadrilla: cuadrillas){
            if (cuadrilla.getId() == idCuad){
                return Optional.of(cuadrilla);
            }
        }
        return Optional.empty();
    }
}
