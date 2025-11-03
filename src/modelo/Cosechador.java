package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import utilidades.Rut;


public class Cosechador extends Persona {

    private LocalDate fechaNacimiento;

        // Relaciones: un cosechador puede tener muchas asignaciones
    private ArrayList<Cuadrilla> cuadrillas;

    public Cosechador(Rut rut, String nombre, String email, String direccion, LocalDate fechaNacimiento) {
        super(rut, nombre, email, direccion);
        this.fechaNacimiento = fechaNacimiento;
        this.cuadrillas = new ArrayList<>();
    }


    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void addCuadrilla(CosechadorAsignado cosAs) {
        if (cosAs != null){
            this.cuadrillas.add(cosAs.getCuadrilla());
        }
    }

    public Cuadrilla[] getCuadrillas() {
        return cuadrillas.toArray(new Cuadrilla[cuadrillas.size()]);
    }
}


