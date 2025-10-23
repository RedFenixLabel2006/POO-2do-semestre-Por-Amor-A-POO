package modelo;
import utilidades.*;

public abstract class Persona {
    private Rut rut;
    private String nombre;
    private String email;
    private String Direccion;
    public Persona(Rut rut, String nombre, String email, String Direccion) {
        this.rut = rut;
        this.nombre = nombre;
        this.email = email;
        this.Direccion = Direccion;
    }

    // get and set

    public Rut getRut() {
        return rut;
    }
    public String getNombre() {
        return nombre;
    }
    public String getEmail() {

        return email;
    }
    public String getDireccion() {
        return Direccion;
    }
    public void setDireccion(String Direccion) {
        this.Direccion = Direccion;
    }
    public void setEmail(String email) {
        this.email = email;
    }




}
