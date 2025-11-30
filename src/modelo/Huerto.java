package modelo;

import utilidades.EstadoFenologico;
import utilidades.GestionHuertosException;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Optional;

public class Huerto implements Serializable {
    private String nombre;
    private float superficie;
    private String ubicacion;

    private ArrayList<Cuartel>  cuarteles;
    private Propietario propietario;
    public Huerto(String nombre, float superficie, String ubicacion , Propietario propietario) {
        this.nombre = nombre;
        this.superficie = superficie;
        this.ubicacion = ubicacion;
        this.propietario = propietario;
        this.cuarteles = new ArrayList<>();
        propietario.addHuerto(this);
    }
    public String getNombre() {
        return nombre;
    }
    public float getSuperficie() {
        return superficie;
    }
    public void setSuperficie(float superficie) {
        this.superficie = superficie;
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

    public void addCuartel(int id, float superficie, Cultivo cultivo )throws GestionHuertosException {
        if (findCuartelById(id).isPresent()) {
            throw new GestionHuertosException("Ya existe un cuartel con este id en este huerto");
        }
        float s = 0;
        for (Cuartel c : cuarteles) {
            s += c.getSuperficie();
        }
        if (s+superficie > this.superficie) {
            throw new GestionHuertosException("Cuartel excede el tamanio restante de huerto");
        }
        cuarteles.add(new Cuartel(id,superficie,cultivo, this));
    }
    public Optional<Cuartel> getCuartelById(int id){
        for(Cuartel c : cuarteles){
            if(c.getId() == id){
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }
    public Cuartel[] getCuarteles(){
        return  cuarteles.toArray(new Cuartel[cuarteles.size()]);
    }

    public void setEstadoCuartel(int id, EstadoFenologico estado)throws GestionHuertosException{
        Cuartel c = findCuartelById(id).orElseThrow(()-> new GestionHuertosException("No se encuentra cuartel con este id en este huerto"));

        if (!c.setEstado(estado)){
            throw new GestionHuertosException("Estado fenealogico no posible");
        }
    }

    public Optional<Cuartel> findCuartelById(int id) {
        for(Cuartel c : cuarteles){
            if(c.getId() == id){
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }
}
