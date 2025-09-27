public class Cuadrilla {
    private int id;
    private String nombre;
    public static int maximoCosechadores;


    public Cuadrilla(int id, String nom, PlanCosecha cosecha) {
        this.id = id;
        nombre = nom;

    }

    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public Supervisor getSupervisor(){
        return Supervisor;
    }

}
