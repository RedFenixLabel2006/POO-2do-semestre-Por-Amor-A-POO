import java.util.ArrayList;
import java.util.List;

public class ControlProduccion {
    private List<Supervisor> supervisores;
    private List<Propietario> propietarios;
    private List<Cuadrilla> cuadrillas;
    private List<Cuartel> cuarteles;
    private List<PlanCosecha> planesCosecha;
    private List<Cultivo> cultivos;
    private List<Huerto> huertos;

    public ControlProduccion() {
        this.supervisores = new ArrayList<>();
        this.propietarios = new ArrayList<>();
        this.cuadrillas = new ArrayList<>();
        this.cuarteles = new ArrayList<>();
        this.planesCosecha = new ArrayList<>();
        this.cultivos = new ArrayList<>();
        this.huertos = new ArrayList<>();
    }

    public List<Supervisor> getSupervisores() {
        return supervisores;
    }

    public List<Propietario> getPropietarios() {
        return propietarios;
    }

    public List<Cuadrilla> getCuadrillas() {
        return cuadrillas;
    }

    public List<Cuartel> getCuarteles() {
        return cuarteles;
    }

    public List<PlanCosecha> getPlanesCosecha() {
        return planesCosecha;
    }

    public List<Cultivo> getCultivos() {
        return cultivos;
    }

    public List<Huerto> getHuertos() {
        return huertos;
    }
}