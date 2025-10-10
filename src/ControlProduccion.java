import java.time.LocalDate;
import java.util.ArrayList;


public class ControlProduccion {

    private ArrayList<Cultivo> cultivos;
    private ArrayList<Huerto> huertos;
    private ArrayList<PlanCosecha> planes;
    private ArrayList<Persona> personas;
    private ArrayList <Cuartel> cuarteles;

    public boolean createPropietario(Rut rut, String nombre, String email, String dirParticular, String dirComercial){

        if (buscarPersonas(rut, Propietario.class) == null){
            Propietario propietario = new Propietario(rut, nombre, email, dirParticular, dirComercial);
            personas.add(propietario);
            return true;
        } else{
            return false;
        }
    }

    public boolean createSupervisor(Rut rut, String nombre, String email, String direccion, String profesion){
        if (buscarPersonas(rut, Supervisor.class) == null){
            Supervisor supervisor = new Supervisor(rut, nombre, email, direccion, profesion);
            personas.add(supervisor);
            return true;
        } else {
            return false;
        }
    }

    public boolean createCosechador(Rut rut, String nombre, String email, String direccion, LocalDate fechaNacimiento){
        if (buscarPersonas(rut, Cosechador.class) == null){
            Cosechador cosechador = new Cosechador(rut, nombre, email, direccion, fechaNacimiento);
            personas.add(cosechador);
            return true;
        } else{
            return false;
        }

    }

    public boolean createCultivo(int id, String especie, String variedad, float rendimiento){
        if (buscarCultivo(id) != null){
            cultivos.add(buscarCultivo(id));
            return true;
        }
        return false;
    }

    public boolean createHuerto(String nombre, Float superficie, String ubicacion, Rut rutPropietario){

        if(buscarHuerto(nombre)!=null){return false;}

       if (buscarPersonas(rutPropietario,Propietario.class) != null) {
            //esta linea esta mal o bien el intel anda perdido
            Huerto h = new Huerto(nombre, superficie, ubicacion, buscarPersonas(rutPropietario, Propietario.class));
            huertos.add(h);

              return true;
       }


        return false;
    }

    private <t extends Persona> t buscarPersonas(Rut rut, Class<t> clase){
        for(Persona p : personas){
            if (p.getRut().equals(rut)){
                if(clase.equals(p.getClass())){
                    return clase.cast(p);
                }
            }
        }
        return null;
    }

    private Cultivo buscarCultivo(int id){
        for (Cultivo c : cultivos){
            if (id == (c.getId())){return c;}
        }
        return  null;
    }

    private Huerto buscarHuerto(String nom){
        for (Huerto h : huertos){
            if (nom.equals(h.getNombre())){
                return h;
            }
        }
        return  null;
    }

    private PlanCosecha buscarPlanCosecha(int id){
        for (PlanCosecha pc : planes){
            if (id == (pc.getId())){return pc;}
        }
        return null;
    }



    public boolean addCuartelToHuerto(String nombreHuerto, int idCuartel, float superficie, int idCultivo ){
        if (buscarHuerto(nombreHuerto) != null){
            buscarHuerto(nombreHuerto).addCuartel(idCuartel,superficie, buscarCultivo(idCultivo));
            return true;
        }
        return false;
    }

    public boolean createPlanCosecha(int idPlan, String nom, LocalDate inicio, LocalDate finEstim, double meta, float precioBase, String nomHuerto, int idCuartel ){
        if (buscarPlanCosecha(idPlan) == null){
            if (inicio.isAfter(finEstim)){
                if (buscarHuerto(nomHuerto) != null && buscarHuerto(nomHuerto).getCuartel(idCuartel) != null) {
                    Cuartel cuartel = buscarHuerto(nomHuerto).getCuartel(idCuartel);
                    planes.add(new PlanCosecha(idPlan,nom,inicio,finEstim,meta,precioBase,cuartel));
                    return true;
                }
            }
        }
        return false;
    }

    public boolean addCuadrillaToPlan(int idPlan, int idCuad, String nomCuad, Rut rutSup){



        if (buscarPlanCosecha(idPlan) == null){
            return false;
        } else{
            PlanCosecha cosecha = buscarPlanCosecha(idPlan);
            Supervisor supervisor = buscarPersonas(rutSup,Supervisor.class);
            Cuadrilla[] cuadrillas = cosecha.getCuadrillas();

            if (supervisor == null || supervisor.getCuadrilla() != null){
                return false;
            }
            for (Cuadrilla c : cuadrillas){
                if (c.getId() == (idCuad)){
                    return false;
                }
            }
            cosecha.addCuadrilla(idCuad,nomCuad, supervisor);
            return true;
        }
    }

    public boolean addCosechadorToCuadrilla(int idPlan, int idCuadrilla, LocalDate fInicio, LocalDate fFin, double meta, Rut rutCosechador){
        Cuadrilla cuad;
        if (buscarPlanCosecha(idPlan) == null){
            return false;
        } else {
            PlanCosecha plan = buscarPlanCosecha(idPlan);
            Cuadrilla[] cuadrillas = plan.getCuadrillas();
            Cosechador cose = buscarPersonas(rutCosechador,Cosechador.class);

            if (plan.getInicio().isAfter(fInicio) || plan.getFinEstimado().isBefore(fFin) || cose == null){
                return false;
            }

            for (Cuadrilla c : cuadrillas){
                if (c.getId() == (idCuadrilla)){
                    cuad = c;

                    plan.addCosechadorToCuadrilla(cuad.getId(),fInicio,fFin,meta,cose);
                }
            }

        }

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

    public String[] listPlanesCosecha() {
        if (planes.isEmpty()) return new String[0];
        String[] arr = new String[planes.size()];
        for (int i = 0; i < planes.size(); i++) {
            PlanCosecha p = planes.get(i);
            arr[i] = p.getId() + ";" + p.getNombre() + ";" + p.getInicio() + ";" + p.getFinEstimado();
        }
        return arr;
    }
}
