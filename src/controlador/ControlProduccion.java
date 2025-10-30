package controlador;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import utilidades.GestionHuertosException;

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

    public void createPropietario(Rut rut, String nombre, String email, String dirParticular, String dirComercial)throws GestionHuertosException{

        if (findPropietarioByRut(rut).isEmpty()) {
            personas.add(new Propietario(rut,nombre,email,dirParticular,dirComercial));
        } else {
            throw new GestionHuertosException("Ya existe un Propietario con este rut");
        }

    }

    public void createSupervisor(Rut rut, String nombre, String email, String direccion, String profesion) throws GestionHuertosException{
        if (findSupervisorByRut(rut).isEmpty()) {
            personas.add(new Supervisor(rut,nombre,email,direccion,profesion));
        } else {
            throw new GestionHuertosException("Ya existe un Supervisor con este rut");
        }
    }

    public void createCosechador(Rut rut, String nombre, String email, String direccion, LocalDate fechaNacimiento) throws GestionHuertosException{
        if (findCosechadorByRut(rut).isEmpty()) {
            personas.add(new Cosechador(rut ,nombre,email,direccion,fechaNacimiento));
        } else {
            throw new GestionHuertosException("Ya existe un Cosechador con este rut");
        }

    }

    public void createCultivo(int id, String especie, String variedad, float rendimiento)throws GestionHuertosException{
        if (findCultivoById(id).isEmpty()){
            cultivos.add(new Cultivo(id, especie, variedad, rendimiento));
        } else {
            throw new GestionHuertosException("Ya existe un cultivo con este id");
        }
    }


    public void createHuerto(String nombre, Float superficie, String ubicacion, Rut rutPropietario) throws GestionHuertosException{

     if (findHuertoByNombre(nombre).isPresent()){throw new GestionHuertosException("No se puede crear huerto con el mismo nombre");}
     Propietario p = findPropietarioByRut(rutPropietario).orElseThrow(()-> new GestionHuertosException("No existe propietario con este Rut"));

     huertos.add(new Huerto(nombre,superficie,ubicacion,p));
    }

    public void addCuartelToHuerto(String nombreHuerto, int idCuartel, float superficie, int idCultivo )throws GestionHuertosException{
        Huerto huerto = findHuertoByNombre(nombreHuerto).orElseThrow(() -> new GestionHuertosException("No existe un huerto con este nombre"));
        Cultivo cultivo = findCultivoById(idCultivo).orElseThrow(() -> new GestionHuertosException("No existe cultivo con ese id"));

        huerto.addCuartel(idCuartel,superficie,cultivo);

    }

    public void changeEstadoCuartel(String nomHuerto, int idCuartel, EstadoFenologico estado)throws GestionHuertosException{
        Huerto h = findHuertoByNombre(nomHuerto).orElseThrow(()-> new GestionHuertosException("No existe huerto con este nombre"));
        Cuartel c = h.findCuartelById(idCuartel).orElseThrow(() -> new GestionHuertosException("No existe cuartel con ese id en este huerto") );

        h.setEstadoCuartel(idCuartel, estado);
    }

    public void createPlanCosecha(int idPlan, String nom, LocalDate inicio, LocalDate finEstim, double meta, float precioBase, String nomHuerto, int idCuartel ) throws GestionHuertosException{
        if (findPlanCosechaById(idPlan).isPresent()){
            throw new GestionHuertosException("Ya existe un plan con este id");
        }
        Huerto h = findHuertoByNombre(nomHuerto).orElseThrow(() -> new GestionHuertosException("No exise huerto con este nombre"));
        Cuartel c = h.findCuartelById(idCuartel).orElseThrow(() -> new GestionHuertosException("No existe un cuartel en este huerto con dicho id"));

        PlanCosecha p = new PlanCosecha(idPlan,nom,inicio,finEstim,meta,precioBase,c);
        planes.add(p);

        //control tiene todos los planes cosecha asi q no es necesario q addplancosecha valide si ya lo tiene dado q se
        //esta creando, entonces si no esta creado tampoco puede estar agregado
        c.addPlanCosecha(p);
    }


    public void changeEstadoPlan(int idplan, EstadoFenologico estado){

    }


    public boolean addCuadrillaToPlan(int idPlan, int idCuad, String nomCuad, Rut rutSup){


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


    private Optional<Propietario> findPropietarioByRut(Rut rut){
        for (Persona pe : personas) {
            if (pe.getRut().equals(rut) && pe instanceof Propietario) {
                return Optional.of((Propietario) pe);
            }
        }
        return Optional.empty();
    }

    private Optional<Cosechador> findCosechadorByRut(Rut rut){
        for (Persona pe : personas) {
            if (pe.getRut().equals(rut) && pe instanceof Cosechador) {
                return Optional.of((Cosechador) pe);
            }
        }
        return Optional.empty();
    }

    private Optional<Supervisor> findSupervisorByRut(Rut rut){
        for (Persona pe : personas) {
            if (pe.getRut().equals(rut) && pe instanceof Supervisor) {
                return Optional.of((Supervisor) pe);
            }
        }
        return Optional.empty();
    }

    private Optional<Cultivo> findCultivoById(int id){
        for (Cultivo c : cultivos){
            if (id == (c.getId())){
                return Optional.of(c);
            }
        }
        return  Optional.empty();
    }

    private Optional<Huerto> findHuertoByNombre(String nombre){
        for (Huerto h : huertos){
            if (nombre.equals(h.getNombre())){
                return Optional.of(h);
            }
        }
        return  Optional.empty();
    }

    private Optional <PlanCosecha> findPlanCosechaById(int id){
        for (PlanCosecha p : planes){
            if (id == (p.getId())){
                return Optional.of(p);
            }
        }
        return  Optional.empty();
    }

    private Optional <Pesaje> findPesajeById(int id){
        //pendiente
    }

    private Optional <PagoPesaje> findPagoPesajeById(int id){
        //pendiente
    }


    private void generateTestData() {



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
