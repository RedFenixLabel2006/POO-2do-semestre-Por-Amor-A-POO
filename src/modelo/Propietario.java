package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import utilidades.*;

public class Propietario extends Persona implements Serializable {
    private String direccionComercial;
    private String rutBDComercial;
    private ArrayList<Huerto> huertos;
    public Propietario(Rut rut, String nombre, String email, String direccion, String direccionComercial) {
        super(rut, nombre, email, direccion);
        this.direccionComercial = direccionComercial;
        this.huertos = new ArrayList<>();
    }
    public String getDirComercial() {
        return direccionComercial;
    }

    public void setDirComercial(String direccionComercial) {
        this.direccionComercial = direccionComercial;
    }

    public boolean addHuerto(Huerto h) {
        if (h != null && !huertos.contains(h)) {
            huertos.add(h);
            return true;
        }
        return false;
    }
    public Huerto[] getHuertos() {
        return huertos.toArray(new Huerto[huertos.size()]);
    }
}
