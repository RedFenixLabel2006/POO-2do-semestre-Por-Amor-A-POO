package controlador;


import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import utilidades.GestionHuertosException;

import modelo.*;
import utilidades.*;


public class ControladorProduccion {

    private List<Cultivo> cultivos;
    private List<Huerto> huertos;
    private List<PlanCosecha> planes;
    private List<Persona> personas;
    private List<Pesaje> pesos;
    private List<PagoPesaje> pesosPago;

    private static ControladorProduccion instancia;


    public static ControladorProduccion getInstancia() {
        if (instancia == null) {
            instancia = new ControladorProduccion();
        }
        return instancia;
    }

    private ControladorProduccion(){
        cultivos = new ArrayList<>();
        huertos = new ArrayList<>();
        planes = new ArrayList<>();
        personas = new ArrayList<>();
        pesos = new ArrayList<>();
        pesosPago = new ArrayList<>();

        try {
            readDataFromTextFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (GestionHuertosException e) {
            throw new RuntimeException(e);
        }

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
        //nota dos: yo mismo hice esto y ni recuerdo pq tengo qrevisra pero voy a avanzar mejor
        //nota tres mientras mas lo miro mas me confundo FDJKLSDFJKL, si pueden diganme ustedes q onda
        c.addPlanCosecha(p);
    }


    public void changeEstadoPlan(int idplan, EstadoPlan estado) throws GestionHuertosException{
        //sin documentacion, me guiare solo por excepciones
        PlanCosecha p  = findPlanCosechaById(idplan).orElseThrow(() -> new GestionHuertosException("No existe plan con este id"));
        if (p.setEstado(estado) == false){
            throw new GestionHuertosException("No se puede pasar el estado actual al nuevo");
        }
    }


    public void addCuadrillaToPlan(int idPlan, int idCuad, String nomCuad, Rut rutSup)throws GestionHuertosException{
        PlanCosecha p = findPlanCosechaById(idPlan).orElseThrow(()-> new GestionHuertosException("No existe un plan con este id"));
        Supervisor s = findSupervisorByRut(rutSup).orElseThrow(()-> new GestionHuertosException("No existe un supervisor con este rut"));
        if (s.getCuadrilla() != null){
            throw new GestionHuertosException("Supervisor ya posee una cuadrilla asignada");
        }
        p.addCuadrilla(idCuad,nomCuad,s);
    }

    public void addCosechadorToCuadrilla(int idPlan, int idCuadrilla, LocalDate fInicio, LocalDate fFin, double meta, Rut rutCosechador)throws GestionHuertosException{
        PlanCosecha p = findPlanCosechaById(idPlan).orElseThrow(()-> new GestionHuertosException("No existe un plan con este id"));
        Cosechador c = findCosechadorByRut(rutCosechador).orElseThrow(() -> new GestionHuertosException("No existe cosechador con este rut"));
        if ((fInicio.isEqual(p.getInicio()) || fInicio.isAfter(p.getInicio()))){
            if (fFin.isEqual(p.getFinEstimado()) || fFin.isBefore(p.getFinEstimado())){
                p.addCosechadorToCuadrilla(idCuadrilla,fInicio,fFin,meta,c);
            } else {
                throw new GestionHuertosException("Fecha de termino fuera de plazo de plan");
            }
        } else{
            throw new GestionHuertosException("Fecha de inicio fuera de plazo del plan");
        }
    }

    public void addPesaje(int id, Rut rutCos, int idPlan, int idCuadr, double cantKG, Calidad calidad)throws GestionHuertosException{
        if (findPesajeById(id).isPresent()){
            throw new GestionHuertosException("Ya existe un pesaje con este id");
        }
        Cosechador c = findCosechadorByRut(rutCos).orElseThrow(()-> new GestionHuertosException("No existe cosechador con este rut"));
        PlanCosecha p = findPlanCosechaById(idPlan).orElseThrow(() -> new GestionHuertosException("No existe plan con este id"));
        if (p.getEstado() != EstadoPlan.EJECUTANDO){
            throw new GestionHuertosException("Plan no se encuentra en ejecucion");
        }
        if (p.getCuartel().getEstado() != EstadoFenologico.COSECHA){
            throw new GestionHuertosException("Cuartel no se encuentra en estado fenologico cosecha");
        }
        //al encontrar cosechadorasignado valida entonces q es ese plan y esa cuadrilla
        CosechadorAsignado cs = c.getAsignacion(idCuadr,idPlan).orElseThrow(()-> new GestionHuertosException("Cosechador no asignado a la cuadrilla indicada, en el plan indicado"));
        if ((!LocalDate.now().isAfter(cs.getHasta())) && (!LocalDate.now().isBefore(cs.getDesde()))){
            Pesaje pesaje = new Pesaje(id,cantKG,calidad,LocalDateTime.now(),cs);
            pesos.add(pesaje);
            cs.addPesajes(pesaje);
        } else {
            throw new GestionHuertosException("Fecha actual fuera de asignacion del cosechador");
        }

    }
    public double addPagoPesaje(int id , Rut rutCosechador)throws GestionHuertosException{
        if (findPagoPesajeById(id).isPresent()){
            throw new GestionHuertosException("Ya existe un pago de pesaje con este id");
        }
        Cosechador c = findCosechadorByRut(rutCosechador).orElseThrow(() -> new GestionHuertosException("No existe un cosechador con el rut indicado"));
        CosechadorAsignado[] asignaciones = c.getAsignaciones();
        if (asignaciones.length == 0){
            throw new GestionHuertosException("Cosechador no se encuentra asignado a ninguna cuadrilla");
        }
        List<Pesaje> pesajes = new ArrayList<>();
        for (CosechadorAsignado cS : asignaciones ){
            Pesaje[] pesajecS = cS.getPesajes();
            for (Pesaje p : pesajecS ){
                pesajes.add(p);
            }
        }
        if (pesajes.size() == 0){
            throw new GestionHuertosException("No existen pesajes para este cosechador");
        }
        PagoPesaje pP = new PagoPesaje(id, LocalDate.now(), pesajes);
        pesosPago.add(pP);
        double monto = 0;
        for (Pesaje p : pesajes ){
            p.setPago(pP);
            monto += p.getMonto();
        }
        return monto;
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
                if (s.getCuadrilla() != null){
                    int x = 0;
                    for (CosechadorAsignado cS : s.getCuadrilla().getAsignaciones()){
                        x += cS.getNroPesajesImpagos();
                    }
                    lista.add(s.getRut() + ";" + s.getNombre() + ";" + s.getDireccion() + ";" + s.getEmail() + ";" + s.getProfesion() + ";" + s.getCuadrilla().getNombre() + ";"+s.getCuadrilla().getKilosPesados() + ";" + x);
                }else {
                    lista.add(s.getRut() + ";" + s.getNombre() + ";" + s.getDireccion() + ";" + s.getEmail() + ";" + s.getProfesion() + ";" + "N/A" + ";"+ "0"+ ";" + "0");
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
                double x=0,y = 0;
                for (CosechadorAsignado cs : c.getAsignaciones()){
                    x+= cs.getMontoPesajesImpagos();
                    y+= cs.getMontoPesajesPagos();
                }
                lista.add(c.getRut() + ";" + c.getNombre() + ";"  + c.getDireccion() + ";" + c.getEmail() + ";" + c.getFechaNacimiento() + ";"+ c.getCuadrillas().length + ";" + x+ ";" + y);
            }
        }

        return lista.toArray(new String[lista.size()]);
    }

    public String[] listPlanesCosecha() {
        if (planes.isEmpty()) return new String[0];
        String[] arr = new String[planes.size()];
        for (int i = 0; i < planes.size(); i++) {
            PlanCosecha p = planes.get(i);
            arr[i] = p.getId() + ";" + p.getNombre() + ";" + p.getInicio() + ";" + p.getFinEstimado() + ";" + p.getMetaKilos() + ";" + p.getPrecioBaseKilo() + ";" + p.getEstado() + ";" + p.getCuartel().getId() + ";" + p.getCuartel().getHuerto().getNombre() + ";" + p.getCuadrillas().length + ";" + Math.floor(p.getCumplimientoMeta() * 10)/ 10.0;
        }
        return arr;
    }


    public String[] listPesajes(){
        System.out.println(pesos.size());
        if (pesos.isEmpty()) return new String[0];
        String[] datos = new String[pesos.size()];
        for (int i = 0; i < pesos.size(); i++) {
            Pesaje p = pesos.get(i);
            datos[i] = p.getId() + ";" + p.getFechaHora().toLocalDate() + ";" + p.getCosechadorAsignado().getCosechador().getRut() + ";" + p.getCalidad() + ";" + p.getCantidadKg() + ";" + Math.floor(p.getPrecioKg() * 10)/ 10.0 + ";" +  Math.floor(p.getMonto() * 10)/ 10.0 + ";" + (p.getPagoPesaje() != null ? p.getPagoPesaje().getFecha() : "Impago");
        }
        return datos;
    }

    public String[] listPesajesCosechador(Rut rut)throws GestionHuertosException{
        Cosechador c = findCosechadorByRut(rut).orElseThrow(() -> new GestionHuertosException("No existe cosechador con este Rut"));
        CosechadorAsignado[] cAsignaciones = c.getAsignaciones();
        if (cAsignaciones.length == 0) { throw new GestionHuertosException("Cosechador no posee alguna asignacion a una cuadrilla"); }
        //al no ser todos los pesajes no puedo usar pesajes.size dado que entonces tendre varias posiciones null
        List<Pesaje> pesajes = new ArrayList<>();
        for (CosechadorAsignado cAsignado : cAsignaciones) {
            pesajes.addAll(Arrays.asList(cAsignado.getPesajes()));
        }
        String[] datos= new String[pesajes.size()];
        for (int i = 0; i < pesajes.size(); i++) {
            Pesaje p = pesajes.get(i);
            datos[i] = p.getId()+";"+p.getFechaHora() + ";"+ p.getCalidad()+ ";" + p.getCantidadKg() + ";" + p.getPrecioKg() + ";" + p.getMonto() +";" + (p.getPagoPesaje() != null ? p.getPagoPesaje().getFecha() : "Impago");
        }
        return datos;
    }

    public String[] listPagosPesajes(){
        if (pesosPago.size() == 0){
            return new String[0];
        }
        String[] datos = new String[pesosPago.size()];
        for (int i = 0; i<pesosPago.size(); i++){
            PagoPesaje p = pesosPago.get(i);
            Rut rut = (p.getPesajes()[0].getCosechadorAsignado().getCosechador().getRut());

            datos[i] = p.getId() + ";" + p.getFecha() + ";" + p.getMonto() + ";" + p.getPesajes().length + ";" + rut;
        }
        return datos;
    }

    private void readDataFromTextFile() throws IOException, GestionHuertosException {
        try {
            Scanner br = new Scanner(new FileReader("src/datosInicio.txt"));
            String linea = "";
            while (br.hasNextLine()) {
                linea = br.nextLine();
                if (!linea.isEmpty() && linea.charAt(0) != '#'){
                    String[] opciones = linea.split(";");
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    switch (opciones[0]) {
                        case "createPropietario":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++){
                                String[] datos = br.nextLine().split(";");
                                createPropietario(Rut.of(datos[0]),datos[1],datos[2],datos[3],datos[4]);
                            }
                            break;
                        case "createCosechador":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++){
                                String[] datos = br.nextLine().split(";");
                                createCosechador(Rut.of(datos[0]),datos[1],datos[2],datos[3],LocalDate.parse(datos[4],formatter));
                            }
                            break;
                        case "createSupervisor":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++){
                                String[] datos = br.nextLine().split(";");
                                createSupervisor(Rut.of(datos[0]),datos[1],datos[2],datos[3],datos[4] );
                            }
                            break;
                        case "createCultivo":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++){
                                String[] datos = br.nextLine().split(";");
                                createCultivo(Integer.parseInt(datos[0]),datos[1], datos[2], Float.parseFloat(datos[3]));
                            }
                            break;
                        case "createHuerto":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++){
                                String[] datos = br.nextLine().split(";");
                                createHuerto(datos[0], Float.parseFloat(datos[1]),datos[2],Rut.of(datos[3]));
                            }
                            break;
                        case "addCuartelToHuerto":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++){
                                String[] datos = br.nextLine().split(";");
                                addCuartelToHuerto(datos[0],Integer.parseInt(datos[1]),Float.parseFloat(datos[2]),Integer.parseInt(datos[3]));
                            }
                            break;
                        case "createPlanCosecha":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++) {
                                String[] datos = br.nextLine().split(";");
                                createPlanCosecha(Integer.parseInt(datos[0]), datos[1], LocalDate.parse(datos[2],formatter), LocalDate.parse(datos[3],formatter) , Double.parseDouble(datos[4]), Float.parseFloat(datos[5]),datos[6], Integer.parseInt(datos[7]));
                            }
                            break;
                        case "addCuadrillaToPlan":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++) {
                                String[] datos = br.nextLine().split(";");
                                addCuadrillaToPlan(Integer.parseInt(datos[0]), Integer.parseInt(datos[1]), datos[2], Rut.of(datos[3]));

                            }
                            break;

                        case "addCosechadorToCuadrilla":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++) {
                                String[] datos = br.nextLine().split(";");
                                addCosechadorToCuadrilla(Integer.parseInt(datos[0]), Integer.parseInt(datos[1]), LocalDate.parse(datos[2], formatter), LocalDate.parse(datos[3], formatter), Double.parseDouble(datos[4]), Rut.of(datos[5]));
                            }
                            break;

                        case "changeEstadoPlan":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++) {
                                String[] datos = br.nextLine().split(";");
                                changeEstadoPlan(Integer.parseInt(datos[0]), EstadoPlan.valueOf(datos[1]));
                            }
                            break;

                        case "changeEstadoCuartel":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++) {
                                String[] datos = br.nextLine().split(";");
                                changeEstadoCuartel(datos[1], Integer.parseInt(datos[0]), EstadoFenologico.valueOf(datos[2]));
                            }
                            break;

                        case "addPesaje":
                            for (int i = 0; i < Integer.parseInt(opciones[1]); i++) {
                                String[] datos = br.nextLine().split(";");
                                addPesaje(Integer.parseInt(datos[0]), Rut.of(datos[1]), Integer.parseInt(datos[2]), Integer.parseInt(datos[3]), Double.parseDouble(datos[4]), Calidad.valueOf(datos[5]));
                            }
                            break;

                        default:
                            System.out.println("No existe este metodo");
                    }
                }

            }
        } catch (IOException e){
            System.out.println("No se encuentra la ruta dada");
        }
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
        for (Pesaje p : pesos){
            if (id == (p.getId())){
                return Optional.of(p);
            }
        }
        return  Optional.empty();
    }

    private Optional <PagoPesaje> findPagoPesajeById(int id){
        for (PagoPesaje p : pesosPago){
            if (id == (p.getId())){
                return Optional.of(p);
            }
        }
        return  Optional.empty();
    }

}
