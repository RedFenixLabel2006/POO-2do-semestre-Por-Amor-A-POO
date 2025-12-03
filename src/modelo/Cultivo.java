package modelo;

import java.io.Serializable;
import java.util.ArrayList;


public class Cultivo implements Serializable {
    private int id;
    private String especie;
    private String variedad;
    private float rendimiento;
    private ArrayList<Cuartel> cuarteles;

    public Cultivo(int id, String especie, String variedad, float rendimiento) {
        this.id = id;
        this.especie = especie;
        this.variedad = variedad;
        this.rendimiento = rendimiento;
        this.cuarteles = new ArrayList<>();
    }
    public int getId() {return id;}
    public String getEspecie() {return especie;}
    public String getVariedad() {return variedad;}
    public float getRendimiento() {return rendimiento;}
    public void setRendimiento(float rendimiento) {this.rendimiento = rendimiento;}
    public boolean addCuartel(Cuartel cuartel) {
        if(cuartel == null || cuarteles.contains(cuartel)){return false;}
        return cuarteles.add(cuartel);
    }
    public Cuartel[]  getCuarteles() {
        return cuarteles.toArray(new Cuartel[cuarteles.size()]);
    }

}
