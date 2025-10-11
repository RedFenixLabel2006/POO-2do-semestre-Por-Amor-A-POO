import java.time.LocalDate;
import java.util.ArrayList;


public class Cosechador extends Persona {

    private LocalDate fechaNacimiento;

    // Relaciones: un cosechador puede tener muchas asignaciones
    private ArrayList<CosechadorAsignado> asignaciones;

    public Cosechador(Rut rut, String nombre, String email, String direccion, LocalDate fechaNacimiento) {
        super(rut, nombre, email, direccion);
        this.fechaNacimiento = fechaNacimiento;
        this.asignaciones = new ArrayList<>();
    }


    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void addCuadrilla(CosechadorAsignado cosAs) {
        this.asignaciones.add(cosAs);
    }

    public Cuadrilla[] getCuadrillas() {
        Cuadrilla[] cuadrillas = new Cuadrilla[asignaciones.size()];

        for (int i = 0; i < asignaciones.size(); i++) {
            CosechadorAsignado asign = asignaciones.get(i);
            if (asign != null && asign.getCuadrilla() != null) {
                cuadrillas[i] = asign.getCuadrilla();
            }
        }
        return cuadrillas;
    }
}


