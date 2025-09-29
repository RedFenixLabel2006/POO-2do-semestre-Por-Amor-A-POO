import java.util.ArrayList;
import java.util.List;

public class Cuartel {
    private int id;
    private float superficie;
    private EstadoFenologico estadoFenologico;
    private Cultivo cultivo;
    private Huerto huerto;
    private List<PlanCosecha> planesCosecha;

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

    public EstadoFenologico getEstadoFenologico() {
        return estadoFenologico;
    }

    // Setters
    public void setEstadoFenologico(EstadoFenologico estadoFenologico) {
        this.estadoFenologico = estadoFenologico;
    }

    // Manejo de Planes de Cosecha
    public List<PlanCosecha> getPlanesCosecha() {
        return planesCosecha;
    }

    public void agregarPlanCosecha(PlanCosecha plan) {
        if (plan != null) {
            planesCosecha.add(plan);
        }
    }

    // Retorna el nombre del cultivo
    public String getNombreCultivo() {
        return cultivo != null ? cultivo.getNombre() : "Sin cultivo";
    }
}
