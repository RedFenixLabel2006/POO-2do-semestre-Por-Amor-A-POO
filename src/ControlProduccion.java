import java.util.ArrayList;

public class ControlProduccion {
    private ArrayList<Propietario> propietarios;
    private ArrayList<Supervisor> supervisores;
    private ArrayList<Cosechador> cosechadores;
    private ArrayList<Cultivo> cultivos;
    private ArrayList<Huerto> huertos;
    private ArrayList<PlanCosecha> planes;

    // Constructor
    public ControlProduccion() {
        this.propietarios = new ArrayList<>();
        this.supervisores = new ArrayList<>();
        this.cosechadores = new ArrayList<>();
        this.cultivos = new ArrayList<>();
        this.huertos = new ArrayList<>();
        this.planes = new ArrayList<>();
    }

    // ---------------- LISTADOS ----------------

    // Listar cultivos
    public String[] listCultivos() {
        if (cultivos.isEmpty()) return new String[0];
        String[] arr = new String[cultivos.size()];
        for (int i = 0; i < cultivos.size(); i++) {
            Cultivo c = cultivos.get(i);
            arr[i] = c.getId() + ";" + c.getEspecie() + ";" + c.getVariedad() + ";" + c.getRendimiento();
        }
        return arr;
    }

    // Listar huertos
    public String[] listHuertos() {
        if (huertos.isEmpty()) return new String[0];
        String[] arr = new String[huertos.size()];
        for (int i = 0; i < huertos.size(); i++) {
            Huerto h = huertos.get(i);
            arr[i] = h.getNombre() + ";" + h.getSuperficie() + ";" + h.getUbicacion();
        }
        return arr;
    }

    // Listar propietarios
    public String[] listPropietarios() {
        if (propietarios.isEmpty()) return new String[0];
        String[] arr = new String[propietarios.size()];
        for (int i = 0; i < propietarios.size(); i++) {
            Propietario p = propietarios.get(i);
            arr[i] = p.getRut() + ";" + p.getNombre() + ";" + p.getEmail() + ";" + p.getDireccion();
        }
        return arr;
    }

    // Listar supervisores
    public String[] listSupervisores() {
        if (supervisores.isEmpty()) return new String[0];
        String[] arr = new String[supervisores.size()];
        for (int i = 0; i < supervisores.size(); i++) {
            Supervisor s = supervisores.get(i);
            arr[i] = s.getRut() + ";" + s.getNombre() + ";" + s.getEmail() + ";" + s.getDireccion();
        }
        return arr;
    }

    // Listar cosechadores
    public String[] listCosechadores() {
        if (cosechadores.isEmpty()) return new String[0];
        String[] arr = new String[cosechadores.size()];
        for (int i = 0; i < cosechadores.size(); i++) {
            Cosechador c = cosechadores.get(i);
            arr[i] = c.getRut() + ";" + c.getNombre() + ";" + c.getEmail() + ";" + c.getDireccion();
        }
        return arr;
    }

    // Listar planes de cosecha
    public String[] listPlanes() {
        if (planes.isEmpty()) return new String[0];
        String[] arr = new String[planes.size()];
        for (int i = 0; i < planes.size(); i++) {
            PlanCosecha p = planes.get(i);
            arr[i] = p.getId() + ";" + p.getNombre() + ";" + p.getInicio() + ";" + p.getFinEstimado();
        }
        return arr;
    }
}
