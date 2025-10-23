package controlador;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.*;
import utilidades.*;


public class ControlProduccion {

    private ArrayList<Cultivo> cultivos = new ArrayList<>();
    private ArrayList<Huerto> huertos = new ArrayList<>();
    private ArrayList<PlanCosecha> planes = new ArrayList<>();
    private ArrayList<Persona> personas = new ArrayList<>();

    {
        generateTestData();
    }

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
        if (buscarCultivo(id) == null){
            cultivos.add(new Cultivo(id, especie, variedad, rendimiento));
            return true;
        }
        return false;
    }

    public boolean createHuerto(String nombre, Float superficie, String ubicacion, Rut rutPropietario){

        if(buscarHuerto(nombre)!=null){return false;}

       if (buscarPersonas(rutPropietario, Propietario.class) != null) {
            //esta linea esta mal o bien el intel anda perdido
            Huerto h = new Huerto(nombre, superficie, ubicacion, buscarPersonas(rutPropietario, Propietario.class));
            huertos.add(h);

              return true;
       }


        return false;
    }

    private <t extends Persona> t buscarPersonas(Rut rut, Class<t> clase){
        for(Persona p : personas){
            if (p.getRut().equals(rut) && clase.equals(p.getClass())){
                return clase.cast(p);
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
            if (inicio.isBefore(finEstim)){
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
            Supervisor supervisor = buscarPersonas(rutSup, Supervisor.class);

            if (supervisor == null || supervisor.getCuadrilla() != null){
                return false;
            }
            if (buscarCuadrilla(idCuad,idPlan) != null){
                return false;
            }else {
                cosecha.addCuadrilla(idCuad,nomCuad, supervisor);
                return true;

            }
        }
    }

    public boolean addCosechadorToCuadrilla(int idPlan, int idCuadrilla, LocalDate fInicio, LocalDate fFin, double meta, Rut rutCosechador){
        if (buscarPlanCosecha(idPlan) == null){
            return false;
        } else {
            PlanCosecha plan = buscarPlanCosecha(idPlan);
            Cosechador cose = buscarPersonas(rutCosechador, Cosechador.class);

            if (plan.getInicio().isAfter(fInicio) || plan.getFinEstimado().isAfter(fFin) || cose == null){
                return false;
            }


            Cuadrilla cuad = buscarCuadrilla(idCuadrilla,idPlan);
            if (cuad !=  null){
                plan.addCosechadorToCuadrilla(cuad.getId(),fInicio,fFin,meta,cose);
                return true;
            }
        }


        return false;
    }

    private Cuadrilla buscarCuadrilla(int id, int planid){
        PlanCosecha plan = buscarPlanCosecha(planid);
        if (plan != null){
            Cuadrilla[] cuadrillas = plan.getCuadrillas();
            for (Cuadrilla cuad : cuadrillas){
                if (cuad.getId() == id){
                    return cuad;
                }
            }

        }
        return null;
    }

    public String[] listCultivos() {
        if (cultivos.isEmpty()) return new String[0];
        String[] arr = new String[cultivos.size()];
        for (int i = 0; i < cultivos.size(); i++) {
            Cultivo c = cultivos.get(i);
            arr[i] = c.getId() + ";" + c.getEspecie() + ";" + c.getVariedad() + ";" + c.getRendimiento() + ";"+c.getCuarteles().length;
        }
        return arr;
    }


    public String[] listHuertos() {
        if (huertos.isEmpty()) return new String[0];
        String[] arr = new String[huertos.size()];
        for (int i = 0; i < huertos.size(); i++) {
            Huerto h = huertos.get(i);
            arr[i] = h.getNombre() + ";" + h.getSuperficie() + ";" + h.getUbicacion() +";"+ h.getPropietario().getRut() + ";"+h.getPropietario().getNombre() +";"+ h.getCuarteles().length;
        }
        return arr;
    }


    public String[] listPropietarios() {
        if (personas.isEmpty()) {return new String[0];}

        List<String> lista = new ArrayList<>();
        for ( Persona persona : personas) {
            if (persona instanceof Propietario){
                Propietario p = (Propietario) persona;
                lista.add(p.getRut() + ";" + p.getNombre() + ";" + p.getDireccion() + ";" + p.getEmail() + ";"+ p.getDirComercial()+ ";" + p.getHuertos().length);
            }
        }

        return lista.toArray(new String[lista.size()]);
    }


    public String[] listSupervisores() {
        if (personas.isEmpty()) {return new String[0];}
        List<String> lista = new ArrayList<>();
        for ( Persona persona : personas) {
            if (persona instanceof Supervisor){
                Supervisor s = (Supervisor) persona;
                if (s.getCuadrilla() != null) {
                    lista.add(s.getRut() + ";" + s.getNombre() + ";" + s.getDireccion() + ";" + s.getEmail() + ";" + s.getProfesion() + ";" + s.getCuadrilla().getNombre());
                } else {
                    lista.add(s.getRut() + ";" + s.getNombre() + ";" + s.getDireccion() + ";" + s.getEmail() + ";" + s.getProfesion() + ";" + "N/A");
                }
            }
        }

        return lista.toArray(new String[lista.size()]);
    }

    public String[] listCosechadores() {
        if (personas.isEmpty()) {return new String[0];}

        List<String> lista = new ArrayList<>();
        for ( Persona persona : personas) {
            if (persona instanceof Cosechador){
                Cosechador c = (Cosechador) persona;
                lista.add(c.getRut() + ";" + c.getNombre() + ";"  + c.getDireccion() + ";" + c.getEmail() + ";" + c.getFechaNacimiento() + ";"+ c.getCuadrillas().length);
            }
        }

        return lista.toArray(new String[lista.size()]);
    }

    public String[] listPlanesCosecha() {
        if (planes.isEmpty()) return new String[0];
        String[] arr = new String[planes.size()];
        for (int i = 0; i < planes.size(); i++) {
            PlanCosecha p = planes.get(i);
            arr[i] = p.getId() + ";" + p.getNombre() + ";" + p.getInicio() + ";" + p.getFinEstimado() + ";" + p.getMetaKilos() + ";" + p.getPrecioBaseKilo() + ";" + p.getEstado() + ";" + p.getCuartel().getId() + ";" + p.getCuartel().getHuerto().getNombre() + ";" + p.getCuadrillas().length;
        }
        return arr;
    }


    private void generateTestData() {

        Rut rutProp = new Rut("22.193.400-8");
        Rut rutSup = new Rut("11.111.111-1");
        Rut rutCose = new Rut("22.232.233-2");

        createPropietario(rutProp, "Lucas", "lucas@hola.com", "Los Santos", "Av. Principal 100");
        createSupervisor(rutSup, "modelo.Supervisor", "edgar@hola.com", "Calle Norte 500", "Ingeniero Agrónomo");
        createCosechador(rutCose, "modelo.Cosechador", "rodo@gmail.com", "Avenida X", LocalDate.of(1995, 3, 10));


        createCultivo(10, "Trigo", "Invierno", 2.5f);


        createHuerto("modelo.Huerto Otoño", 1000f, "Los Santos", rutProp);


        addCuartelToHuerto("modelo.Huerto Otoño", 101, 500f, 10);


        createPlanCosecha(1212, "Cosecha Trigo 2000",
                LocalDate.of(2000, 10, 26),
                LocalDate.of(2000, 10, 30),
                100.0, 500.0f, "modelo.Huerto Otoño", 101);

        addCuadrillaToPlan(1212, 1, "modelo.Cuadrilla Norte", rutSup);
        addCosechadorToCuadrilla(1212, 1,
                LocalDate.of(2000, 10, 26),
                LocalDate.of(2000, 10, 30),
                50.0, rutCose);

        System.out.println("Datos de prueba generados");
    }
    
}
