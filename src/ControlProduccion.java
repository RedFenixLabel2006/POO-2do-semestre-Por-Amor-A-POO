import java.time.LocalDate;
import java.util.ArrayList;

public class ControlProduccion {


    private ArrayList<Persona> personas;
    private ArrayList<Huerto> huertos;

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
}
