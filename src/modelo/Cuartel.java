package modelo;

import utilidades.EstadoFenologico;

import java.util.ArrayList;

public class Cuartel {
    private int id;
    private float superficie;
    private EstadoFenologico estadoFenologico;
    private Cultivo cultivo;
    private Huerto huerto;
    private ArrayList<PlanCosecha> planesCosecha;

    public Cuartel(int id, float superficie, Cultivo cultivo, Huerto huerto) {
        this.id = id;
        this.superficie = superficie;
        this.cultivo = cultivo;
        this.huerto = huerto;
        this.estadoFenologico = EstadoFenologico.REPOSO_INVERNAL; // Valor inicial
        this.planesCosecha = new ArrayList<>();
    }

    // Getters
    public int getId() {
        return id;
    }

    public float getSuperficie() {
        return superficie;
    }

    public Cultivo getCultivo() {
        return cultivo;
    }

    public Huerto getHuerto() {
        return huerto;
    }

    public EstadoFenologico getEstado() {
        return estadoFenologico;
    }

    public float getRendimientoEsperado(){
        return cultivo.getRendimiento();
    }



    // Setters
    public void setEstado(EstadoFenologico estadoFenologico) {
        this.estadoFenologico = estadoFenologico;
    }

    public void addPlanCosecha(PlanCosecha plan) {
        if (plan != null) {
            planesCosecha.add(plan);
        }
    }

    public PlanCosecha[] getPlanesCosecha(){
      return planesCosecha.toArray(new PlanCosecha[planesCosecha.size()]);
    }
}
