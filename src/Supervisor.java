public class Supervisor extends Persona {
    private String profesion;
    private Cuadrilla cuadrilla;
    public Supervisor(Rut rut, String nombre, String email, String direccion, String profesion) {
        super(rut, nombre, email, direccion);
        this.profesion = profesion;
    }
    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public Cuadrilla getCuadrilla() {
        return cuadrilla;
    }

    public void setCuadrilla(Cuadrilla cuadrilla) {
        this.cuadrilla = cuadrilla;
    }
    @Override
    public String toString() {
        return "Supervisor{" +
                "nombre='" + getNombre() + '\'' +
                ", rut=" + getRut() +
                ", email='" + getEmail() + '\'' +
                ", direccion='" + getDireccion() + '\'' +
                ", profesion='" + profesion + '\'' +
                ", cuadrilla=" + (cuadrilla != null ? cuadrilla.getNombre() : "No asignada") +
                '}';
    }
}
