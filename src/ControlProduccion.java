import java.time.LocalDate;
import java.util.ArrayList;

public class ControlProduccion {

    private ArrayList<Cultivo> cultivos;
    private ArrayList<Huerto> huertos;
    private ArrayList<PlanCosecha> planes;
    private ArrayList<Persona> personas;

    public boolean createPropietario(Rut rut, String nombre, String email, String dirParticular, String dirComercial){
        for(Persona persona : personas){
            if(persona.getRut().equals(rut)){
                if(persona.getClass().equals(Propietario.class)){
                    return false;
                }
            }
        }
        Propietario propietario = new Propietario(rut, nombre, email, dirParticular, dirComercial);
        personas.add(propietario);
        return true;
    }

    public boolean createSupervisor(Rut rut, String nombre, String email, String direccion, String profesion){
        for(Persona persona : personas){
            if(persona.getRut().equals(rut)){
                if(persona.getClass().equals(Supervisor.class)){
                    return false;
                }
            }
        }
        Supervisor supervisor = new Supervisor(rut, nombre, email, direccion, profesion);
        personas.add(supervisor);
        return true;
    }

    public boolean createCosechador(Rut rut, String nombre, String email, String direccion, LocalDate fechaNacimiento){
        for(Persona persona : personas){
            if(persona.getRut().equals(rut)){
                if(persona.getClass().equals(Cosechador.class)){
                    return false;
                }
            }
        }
        Cosechador cosechador = new Cosechador(rut, nombre, email, direccion, fechaNacimiento);
        personas.add(cosechador);
        return true;
    }

    public boolean createCultivo(int id, String especie, String variedad, float rendimiento){
        return false;
    }

    public boolean createHuerto(String nombre, Float superficie, String ubicacion, Rut rutPropietario){

        for(Huerto huerto : huertos){
            if(huerto.getNombre().equals(nombre)){
                return false;
            }
        }
        for(Persona persona : personas){
            if(persona.getRut().equals(rutPropietario)){
                Propietario prsona = (Propietario) persona;
                Huerto h = new Huerto(nombre, superficie, ubicacion, prsona);
                huertos.add(h);
                return true;
            }
        }
        return false;
    }

    public boolean addCuartelToHuerto(String nombreHuerto, int idCuartel, float superficie, int idCultivo ){
        return false;
    }

    public boolean createPlanCosecha(int idPlan, String nom, LocalDate inicio, LocalDate finEstim, double meta, float precioBase, String nomHuerto, int idCuartel ){
        return false;
    }

    public boolean addCuadrillaToPlan(int idPlan, int idCuad, String nomCuad, Rut rutSup){
        return false;
    }

    public boolean addCosechadorToCuadrilla(int idPlan, int idCuadrilla, LocalDate fInicio, LocalDate fFin, double meta, Rut rutCosechador){
        return false;
    }

    public String[] listCultivos() {
        if (cultivos.isEmpty()) return new String[0];
        String[] arr = new String[cultivos.size()];
        for (int i = 0; i < cultivos.size(); i++) {
            Cultivo c = cultivos.get(i);
            arr[i] = c.getId() + ";" + c.getEspecie() + ";" + c.getVariedad() + ";" + c.getRendimiento();
        }
        return arr;
    }


    public String[] listHuertos() {
        if (huertos.isEmpty()) return new String[0];
        String[] arr = new String[huertos.size()];
        for (int i = 0; i < huertos.size(); i++) {
            Huerto h = huertos.get(i);
            arr[i] = h.getNombre() + ";" + h.getSuperficie() + ";" + h.getUbicacion();
        }
        return arr;
    }


    public String[] listPropietarios() {
        if (personas.isEmpty()) return new String[0];
        String[] arr = new String[personas.size()];
        for (int i = 0; i < personas.size(); i++) {
            if (personas.get(i).getClass().equals(Propietario.class)) {
                Propietario p = (Propietario) personas.get(i);
                arr[i] = p.getRut() + ";" + p.getNombre() + ";" + p.getEmail() + ";" + p.getDireccion();
            }
        }
        return arr;
    }


    public String[] listSupervisores() {
        if (personas.isEmpty()) return new String[0];
        String[] arr = new String[personas.size()];
        for (int i = 0; i < personas.size(); i++) {
            if (personas.get(i).getClass().equals(Supervisor.class)) {
                Supervisor s = (Supervisor) personas.get(i);
                arr[i] = s.getRut() + ";" + s.getNombre() + ";" + s.getEmail() + ";" + s.getDireccion();
            }
        }
        return arr;
    }

    public String[] listCosechadores() {
        if (personas.isEmpty()) return new String[0];
        String[] arr = new String[personas.size()];
        for (int i = 0; i < personas.size(); i++) {
            if (personas.get(i).getClass().equals(Cosechador.class)) {
                Cosechador c = (Cosechador) personas.get(i);
                arr[i] = c.getRut() + ";" + c.getNombre() + ";" + c.getEmail() + ";" + c.getDireccion();
            }
        }
        return arr;
    }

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
