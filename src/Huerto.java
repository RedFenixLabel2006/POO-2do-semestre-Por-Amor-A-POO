import java.util.ArrayList;
public class Huerto {
    private String nombre;
    private float superficie;
    private String ubicacion;

    private ArrayList<Cuartel>  cuarteles;
    private Propietario propietario;
    public Huerto(String nombre, float superficie, String ubicacion , Propietario propietario) {
        this.nombre = nombre;
        this.superficie = (float) superficie;
        this.ubicacion = ubicacion;
        this.propietario = propietario;
        this.cuarteles = new ArrayList<>();
    }
    public String getNombre() {
        return nombre;
    }
    public float getSuperficie() {
        return superficie;
    }
    public void setSuperficie(float superficie) {
        this.superficie = (float) superficie;
    }
    public String getUbicacion() {
        return ubicacion;
    }
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
    public Propietario getPropietario() {
        return propietario;
    }
    public void setPropietario(Persona persona) {
        this.propietario = propietario;
    }
    public boolean addCuartel(int id, float superficie, Cultivo cultivo ){
        if(getCuartelById(id) != null){
            return false;
        }else{
            Huerto h = new Huerto(nombre, superficie, ubicacion, propietario);
            cuarteles.add(new Cuartel(id, superficie, cultivo, h));
            return true;
        }
    }
    public Cuartel getCuartel(int id){
        for(Cuartel c : cuarteles){
            if(c.getId() == id){
                return c;
            }
        }
        return null;
    }
    public Cuartel[] getCuarteles(){
        return  cuarteles.toArray(new Cuartel[cuarteles.size()]);
    }

    private Cuartel getCuartelById(int id) {
        for(Cuartel c : cuarteles){
            if(c.getId() == id){
                return c;
            }
        }
        return null;
    }
}
