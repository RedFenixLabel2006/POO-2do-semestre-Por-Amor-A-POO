package modelo;

import java.util.ArrayList;
import java.util.List;

public class Cuadrilla {
    private int id;
    private String nombre;

    private List<CosechadorAsignado> asignaciones;

    public Cuadrilla(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}