import java.time.LocalDate;
import java.util.ArrayList;

public class Cuadrilla {
    private int id;
    private String nombre;
    public static int maximoCosechadores;

    private Supervisor supervisor;
    private PlanCosecha planCosecha;

    private ArrayList<Cuadrilla> cuadrillas;

    public Cuadrilla(int id, String nom,Supervisor sup, PlanCosecha plan) {
        this.id = id;
        nombre = nom;
        supervisor = sup;
        planCosecha = plan;
    }

    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public Supervisor getSupervisor(){
        return supervisor;
    }

    public PlanCosecha getPlanCosecha(){
        return planCosecha;
    }

    public boolean addCosechador(LocalDate flni, LocalDate fFin, double meta, Cosechador cos ){



        new CosechadorAsignado(flni, fFin, meta, cos)
    }

    public Cosechador[] getCosechadores(){
        //pendiente
        return new Cosechador[];
    }

}
