import java.time.LocalDate;

public class PlanCosecha {

    private int id;
    private String nombre;
    private LocalDate inicio;
    private LocalDate finEstimado;
    private LocalDate finReal;
    private double metaKilos;
    private double precioBaseKilo;
    private EstadoPlan estado;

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

    public Cuartel getCuartel() {
        //pendiente
    }
    public boolean addCuadrilla(int idCuad, String nomCuadrilla, Supervisor supervisor ){
        //pendiente
    }

    public boolean addCosechadorToCuadrilla(int idCuad, LocalDate flni, LocalDate fFin, double meta, Cosechador cos){
        //pendiente
    }

    public Cuadrilla[] getCuadrillas(){
        //pendiente
    }
}
