package modelo;
import utilidades.*;

import java.io.Serializable;

public class Supervisor extends Persona implements Serializable {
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

}
