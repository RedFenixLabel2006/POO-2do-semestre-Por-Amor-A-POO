import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class PlanCosecha {

    private int id;
    private String nombre;
    private LocalDate inicio;
    private LocalDate finEstimado;
    private LocalDate finReal;
    private double metaKilos;
    private double precioBaseKilo;
    private EstadoPlan estado;

    private ArrayList<Cuadrilla> cuadrillas;

    public PlanCosecha(int id, String nom, LocalDate ini, LocalDate finEst, double meta, double precio, Cuartel cuartel ) {
        this.id = id;
        this.nombre = nom;
        this.inicio = ini;
        this.finEstimado = finEst;
        this.metaKilos = meta;
        this.precioBaseKilo = precio;
        estado = EstadoPlan.PLANIFICADO;
    }

    public int getId() {return id;}

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getInicio() {return inicio;}
    public LocalDate getFinEstimado() {return finEstimado;}
    public LocalDate getFinReal() {return finReal;}
    public LocalDate setFinReal(LocalDate finReal) {
        this.finReal = finReal;
    }
    public double getMetaKilos() {return metaKilos;}
    public void setMetaKilos(double metaKilos) {
        this.metaKilos = metaKilos;
    }

    public double getPrecioBaseKilo() {return precioBaseKilo;}
    public void setPrecioBaseKilo(double precioBaseKilo) {
        this.precioBaseKilo = precioBaseKilo;
    }

    public EstadoPlan getEstado() {return estado;}
    public void setEstado(EstadoPlan estado) {this.estado = estado;}

    //Pendiente
    //public Cuartel getCuartel() {}

    public boolean addCuadrilla(int idCuad, String nomCuadrilla, Supervisor supervisor ){
        //pendiente
        for (Cuadrilla cuadrilla: cuadrillas){
            if (cuadrilla.getId() == idCuad){
                return false;
                //Ya exist esta cuadrilla con lo cual es falso
            }
        }
        Cuadrilla nuevaCuadrilla = new Cuadrilla(idCuad, nomCuadrilla, supervisor, this);
        return cuadrillas.add(nuevaCuadrilla);

    }

    public boolean addCosechadorToCuadrilla(int idCuad, LocalDate flni, LocalDate fFin, double meta, Cosechador cos){

        for (Cuadrilla cuadrilla: cuadrillas){
            if (cuadrilla.getId() == idCuad){
                return cuadrilla.addCosechador(flni, fFin, meta, cos);
            }
        }
        return false;
    }

    public Cuadrilla[] getCuadrillas(){
        return cuadrillas.toArray(new Cuadrilla[cuadrillas.size()]);

    }
}
