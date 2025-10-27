package modelo;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import utilidades.Rut; // Asumiendo que 'Rut' está en utilidades

public class Cosechador extends Persona {

    private LocalDate fechaNacimiento;
    private List<CosechadorAsignado> asignaciones;

    public Cosechador(Rut rut, String nombre, String email, String direccion, LocalDate fechaNacimiento) {
        super(rut, nombre, email, direccion);
        this.fechaNacimiento = fechaNacimiento;
        this.asignaciones = new ArrayList<>();
    }

    public void addAsignacion(CosechadorAsignado asignacion) {
        if (!this.asignaciones.contains(asignacion)) {
            this.asignaciones.add(asignacion);
        }
    }

    public List<CosechadorAsignado> getAsignaciones() {
        return asignaciones;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
}