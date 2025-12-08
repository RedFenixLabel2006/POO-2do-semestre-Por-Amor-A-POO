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
        // idea original se cambio por las perdidas de transformacion
        // float s = (float) cuarteles.stream().mapToDouble(Cuartel::getSuperficie).sum();

        float s = cuarteles.stream().map(Cuartel::getSuperficie).reduce(0f, Float::sum);

        if (s+superficie > this.superficie) {
            throw new GestionHuertosException("Cuartel excede el tamanio restante de huerto");
        }
        cuarteles.add(new Cuartel(id,superficie,cultivo, this));
    }
    public Optional<Cuartel> getCuartelById(int id){
        return cuarteles.stream().filter(c -> c.getId() == id).findFirst();
    }
    public Cuartel[] getCuarteles(){
        return  cuarteles.toArray(new Cuartel[0]);
    }

    public void setEstadoCuartel(int id, EstadoFenologico estado)throws GestionHuertosException{
        Cuartel c = findCuartelById(id).orElseThrow(()-> new GestionHuertosException("No se encuentra cuartel con este id en este huerto"));

        if (!c.setEstado(estado)){
            throw new GestionHuertosException("Estado fenealogico no posible");
        }
    }

    public Optional<Cuartel> findCuartelById(int id) {
        return cuarteles.stream().filter(c -> c.getId() == id).findFirst();
    }

}
