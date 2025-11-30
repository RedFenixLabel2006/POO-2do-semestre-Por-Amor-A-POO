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
        Cuadrilla[] cuad = new Cuadrilla[asignaciones.size()];
        for (int i = 0; i < asignaciones.size(); i++) {
            cuad[i] = asignaciones.get(i).getCuadrilla();
        }
        return cuad;
    }

    public Optional<CosechadorAsignado> getAsignacion(int idCuad, int idPlan){
        for (CosechadorAsignado cosAsignado : asignaciones) {
            Cuadrilla c = cosAsignado.getCuadrilla();
            if (c.getId() == idCuad){
                if (c.getPlanCosecha().getId() == idPlan){
                    return Optional.of(cosAsignado);
                }
            }
        }
        return Optional.empty();
    }
    public CosechadorAsignado[] getAsignaciones(){
        if (asignaciones.size() == 0) return new CosechadorAsignado[0];
        return asignaciones.toArray(new CosechadorAsignado[0]);
    }
}


