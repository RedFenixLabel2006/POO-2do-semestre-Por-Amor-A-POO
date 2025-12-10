package modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

import utilidades.Rut;


public class Cosechador extends Persona implements Serializable {

    private LocalDate fechaNacimiento;

        // Relaciones: un cosechador puede tener muchas asignaciones
    private ArrayList<CosechadorAsignado> asignaciones;

    public Cosechador(Rut rut, String nombre, String email, String direccion, LocalDate fechaNacimiento) {
        super(rut, nombre, email, direccion);
        this.fechaNacimiento = fechaNacimiento;
        asignaciones = new ArrayList<>();
    }


    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void addCuadrilla(CosechadorAsignado cosAs) {
        if (cosAs != null){
            asignaciones.add(cosAs);
        }
    }

    public Cuadrilla[] getCuadrillas() {
        return asignaciones.stream()
                .map(CosechadorAsignado::getCuadrilla)
                .toArray(Cuadrilla[]::new);
    }

    public Optional<CosechadorAsignado> getAsignacion(int idCuad, int idPlan){
        return asignaciones.stream().filter(ca -> ca.getCuadrilla().getId() == idCuad).filter(ca -> ca.getCuadrilla().getPlanCosecha().getId() == idPlan).findFirst();
    }
    public CosechadorAsignado[] getAsignaciones(){
        return asignaciones.toArray(new CosechadorAsignado[0]);
    }
}


