import java.util.ArrayList;
public class Propietario extends Persona {
    private String direccionComercial;
    public ArrayList<Huerto> huertos;
    public Propietario(Rut rut, String nombre, String email, String Direccion, String direccionComercial) {
        super(rut, nombre, email, Direccion);
        this.direccionComercial = direccionComercial;
        this.huertos = new ArrayList<>();
    }
    public String getDireccionComercial() {
        return direccionComercial;
    }
    public void setDireccionComercial(String direccionComercial) {
        this.direccionComercial = direccionComercial;
    }
    public boolean addHuerto(Huerto huerto) {
        if(huerto == null){
            return false;
        }
        for(Huerto h : huertos){
            if(h.equals(huerto)){
                return false;
            }
        }
        huertos.add(huerto);
        return true;
    }
    public Huerto[] getHuertos() {
        return huertos.toArray(new Huerto[huertos.size()]);
    }

}
