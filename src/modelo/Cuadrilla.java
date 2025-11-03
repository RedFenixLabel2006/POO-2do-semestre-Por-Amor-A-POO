package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Cuadrilla {
    private int id;
    private String nombre;
    public static int maximoCosechadores;

    private Supervisor supervisor;
    private PlanCosecha planCosecha;

    private ArrayList<CosechadorAsignado> cosechadorAsignados = new ArrayList<>();

    public Cuadrilla(int id, String nom, Supervisor sup, PlanCosecha plan) {
        this.id = id;
        nombre = nom;
        supervisor = sup;
        planCosecha = plan;
        //iniciado asi solo por no uso aun
        maximoCosechadores = 100;
    }

    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public Supervisor getSupervisor(){
        return supervisor;
    }

    public PlanCosecha getPlanCosecha(){
        return planCosecha;
    }

    public boolean addCosechador(LocalDate flni, LocalDate fFin, double meta, Cosechador cos ){

        if (findCosechadorByRut(cos) == null && cosechadorAsignados.size() <= maximoCosechadores) {
            cosechadorAsignados.add(new CosechadorAsignado(flni, fFin, meta, this, cos));
            return true;
        }
        return false;
    }

    public Cosechador[] getCosechadores(){
        return cosechadorAsignados.toArray(new Cosechador[cosechadorAsignados.size()]);
    }

    public static int getMaximoCosechadores(){
        return maximoCosechadores;
    }

    public void setMaximoCosechadores(int maximoCosechadores) {
        this.maximoCosechadores = maximoCosechadores;
    }

    private Cosechador findCosechadorByRut(Cosechador cosechador){
        for (CosechadorAsignado cosechadorAsignado: cosechadorAsignados){
            if (cosechadorAsignado.getCosechador().getRut().equals(cosechador.getRut())){
                return cosechador;
            }
        }
        return null;
    }
}
