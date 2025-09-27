import java.util.ArrayList;
import java.util.Date;

public class Cosechador extends Persona {
    // Atributos propios
    private Date fechaNacimiento;

    // Relaciones: un cosechador puede tener muchas asignaciones
    private ArrayList<CosechadorAsignado> asignaciones;

    // Constructor
    public Cosechador(int id, Rut rut, String nombre, String email,
                      String direccion, Date fechaNacimiento) {
        super(rut, nombre, email, direccion);
        this.fechaNacimiento = fechaNacimiento;
        this.asignaciones = new ArrayList<>();
    }

    // Getters y setters
    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    // Gestión de asignaciones
    public void addAsignacion(CosechadorAsignado asignacion) {
        asignaciones.add(asignacion);
    }

    public void removeAsignacion(CosechadorAsignado asignacion) {
        asignaciones.remove(asignacion);
    }

    public ArrayList<CosechadorAsignado> getAsignaciones() {
        return asignaciones;
    }

    /**
     * Retorna un arreglo con las cuadrillas en las que se encuentra asignado.
     * Si no tiene asignaciones retorna un arreglo de tamaño 0.
     */
    public Cuadrilla[] getCuadrillas() {
        if (asignaciones.isEmpty()) {
            return new Cuadrilla[0];
        }

        Cuadrilla[] cuadrillas = new Cuadrilla[asignaciones.size()];
        for (int i = 0; i < asignaciones.size(); i++) {
            cuadrillas[i] = asignaciones.get(i).getCuadrilla();
        }
        return cuadrillas;
    }
}


