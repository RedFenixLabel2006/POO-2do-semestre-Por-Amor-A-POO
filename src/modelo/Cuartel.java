package modelo;

import utilidades.EstadoFenologico;

import java.io.Serializable;
import java.util.ArrayList;

import static utilidades.EstadoFenologico.POSTCOSECHA;

public class Cuartel implements Serializable {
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
        cultivo.addCuartel(this);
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



    public boolean setEstado(EstadoFenologico estadoFenologico) {

        int ordinalOriginal = this.estadoFenologico.ordinal();
        int ordinalsiguente = estadoFenologico.ordinal();

        if (ordinalOriginal < ordinalsiguente){
            this.estadoFenologico = estadoFenologico;
            return true;
        }
        if (this.estadoFenologico == EstadoFenologico.POSTCOSECHA && estadoFenologico == EstadoFenologico.REPOSO_INVERNAL) {
            this.estadoFenologico = estadoFenologico;
            return true;
        }

        return false;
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
