import java.util.ArrayList;


public class Propietario extends Persona {
    private String direccionComercial;
    private String rutBDComercial;
    private ArrayList<Huerto> huertos;
    public Propietario(Rut rut, String nombre, String email, String direccion,
                       String direccionComercial, String rutBDComercial) {
        super(rut, nombre, email, direccion);
        this.direccionComercial = direccionComercial;
        this.rutBDComercial = rutBDComercial;
        this.huertos = new ArrayList<>();
    }

    public String getDireccionComercial() {
        return direccionComercial;
    }

    public void setDireccionComercial(String direccionComercial) {
        this.direccionComercial = direccionComercial;
    }

    public String getRutBDComercial() {
        return rutBDComercial;
    }

    public void setRutBDComercial(String rutBDComercial) {
        this.rutBDComercial = rutBDComercial;
    }

    // Asociar huerto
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
