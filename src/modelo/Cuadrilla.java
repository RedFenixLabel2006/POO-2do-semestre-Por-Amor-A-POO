package modelo;

import utilidades.GestionHuertosException;
import utilidades.Rut;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

public class Cuadrilla implements Serializable {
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
        sup.setCuadrilla(this);
        planCosecha = plan;
        //valor debug al no usarse aun
        maximoCosechadores = 100;
    }

    public int getId() {return id;}
    public String getNombre() {return nombre;}

    public Supervisor getSupervisor(){
        return supervisor;
    }
    public PlanCosecha getPlanCosecha(){
        return planCosecha;
    }

    public void addCosechador(LocalDate flni, LocalDate fFin, double meta, Cosechador cos ) throws GestionHuertosException {

        if (findCosechadorByRut(cos.getRut()).isPresent()){
            throw new GestionHuertosException("Este cosechador ya esta asignado a esta cuadrilla");
        }
        if (cosechadorAsignados.size()+1 > maximoCosechadores) {
            throw new GestionHuertosException("Maximo de cosechadores alcanzados");
        }
        cosechadorAsignados.add(new CosechadorAsignado(flni, fFin, meta, this ,cos));
    }

    public Cosechador[] getCosechadores(){
        return cosechadorAsignados.stream().map(CosechadorAsignado:: getCosechador).toArray(Cosechador[]::new);
    }

    public double getKilosPesados(){
        return cosechadorAsignados.stream().map(CosechadorAsignado :: getPesajes).flatMap(Arrays::stream).mapToDouble(Pesaje :: getCantidadKg).sum();
    }

    public CosechadorAsignado[] getAsignaciones(){
        return cosechadorAsignados.toArray(new CosechadorAsignado[0]);
    }

    public static int getMaximoCosechadores(){
        return maximoCosechadores;
    }

    public static void setMaximoCosechadores(int maximoCosechadores) {
        Cuadrilla.maximoCosechadores = maximoCosechadores;
    }

    private Optional<Cosechador> findCosechadorByRut(Rut rut) {
        return cosechadorAsignados.stream().map(CosechadorAsignado::getCosechador)
                .filter(c -> c.getRut().equals(rut))
                .findFirst();
    }

}
