package controlador;


import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import persistencia.GestionHuertosIO;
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

    private GestionHuertosIO gestionIO = GestionHuertosIO.getInstance();


    public static ControladorProduccion getInstancia() {
        if (instancia == null) {
            instancia = new ControladorProduccion();
        }
        return instancia;
    }

    private ControladorProduccion() {
        cultivos = new ArrayList<>();
        huertos = new ArrayList<>();
        planes = new ArrayList<>();
        personas = new ArrayList<>();
        pesos = new ArrayList<>();
        pesosPago = new ArrayList<>();

        try {
            readSystemData();
        } catch (GestionHuertosException e) {
            System.out.println(e.getMessage());
        }
        try {

            readDataFromTextFile();
        } catch (IOException e ){
            System.out.println(e.getMessage());
        } catch (GestionHuertosException e) {
            System.out.println(e.getMessage());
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
        if (findPlanCosechaById(idPlan).isPresent()){throw new GestionHuertosException("Ya existe un plan con este id");}
        Huerto h = findHuertoByNombre(nomHuerto).orElseThrow(() -> new GestionHuertosException("No exise huerto con este nombre"));
        Cuartel c = h.findCuartelById(idCuartel).orElseThrow(() -> new GestionHuertosException("No existe un cuartel en este huerto con dicho id"));

        PlanCosecha p = new PlanCosecha(idPlan,nom,inicio,finEstim,meta,precioBase,c);
        planes.add(p);

    }


    public void changeEstadoPlan(int idplan, EstadoPlan estado) throws GestionHuertosException{
        //sin documentacion, me guiare solo por excepciones
        PlanCosecha p  = findPlanCosechaById(idplan).orElseThrow(() -> new GestionHuertosException("No existe plan con este id"));
        if (p.getEstado() == estado) {
            throw new GestionHuertosException("Este plan ya se encuentra en este estado");
        }
        if (!p.setEstado(estado)){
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

        if (asignaciones.length == 0){throw new GestionHuertosException("Cosechador no se encuentra asignado a ninguna cuadrilla");}


        List<Pesaje> pesajes = Arrays.stream(c.getAsignaciones()).flatMap(ca -> Arrays.stream(ca.getPesajes())).toList();

        if (pesajes.isEmpty()){throw new GestionHuertosException("No existen pesajes para este cosechador");}

        pesosPago.add(new PagoPesaje(id, LocalDate.now(), pesajes));
        return pesajes.stream().mapToDouble(Pesaje::getMonto).sum();
    }
    public String[] listCultivos() {
        if (cultivos.isEmpty()) return new String[0];
        return cultivos.stream().sorted((Comparator.comparing(Cultivo::getEspecie)).thenComparing(Cultivo::getVariedad)).map(c -> c.getId() + ";" + c.getEspecie() + ";" + c.getVariedad() + ";" + c.getRendimiento() + ";"+c.getCuarteles().length).toArray(String[]::new);
    }


    public String[] listHuertos() {
        if (huertos.isEmpty()) return new String[0];
        return huertos.stream().map(h -> h.getNombre() + ";" +
                h.getSuperficie() + ";" +
                h.getUbicacion() +";"+
                h.getPropietario().getRut() + ";"+
                h.getPropietario().getNombre() +";"+
                h.getCuarteles().length).toArray(String[]::new);
    }


    public String[] listPropietarios() {
        if (personas.isEmpty()) {return new String[0];}
        return personas.stream().filter(Propietario.class::isInstance).sorted(Comparator.comparing(Persona::getNombre)).map(p ->
                        p.getRut() + "; " +
                        p.getNombre() + "; " +
                        p.getDireccion() + "; " +
                        p.getEmail() + "; "+
                        ((Propietario) p).getDirComercial()+ "; " +
                        ((Propietario) p).getHuertos().length
                )
                .toArray(String[]::new);
    }


    public String[] listSupervisores() {
        if (personas.isEmpty()) {return new String[0];}
        List<String> temp = personas.stream().filter(Supervisor.class::isInstance).map(Supervisor.class::cast).sorted(Comparator.comparingDouble(
                        s -> s.getCuadrilla() != null ? s.getCuadrilla().getKilosPesados() : 0.0))
                    .map(s -> {
                    if (s.getCuadrilla() != null) {
                        int impagos = Arrays.stream(s.getCuadrilla().getAsignaciones())
                                .mapToInt(CosechadorAsignado::getNroPesajesImpagos)
                                .sum();

                        return s.getRut() + ";" + s.getNombre() + ";" + s.getDireccion() + ";"
                                + s.getEmail() + ";" + s.getProfesion() + ";"
                                + s.getCuadrilla().getNombre() + ";"
                                + s.getCuadrilla().getKilosPesados() + ";" + impagos;
                    }

                    return s.getRut() + "; " + s.getNombre() + "; " + s.getDireccion() + "; "
                            + s.getEmail() + "; " + s.getProfesion() + "; "
                            + "N/A; 0; 0";
                    })
                .collect(Collectors.toList());

        Collections.reverse(temp);
        return temp.toArray(new String[0]);
    }

    public String[] listCosechadores() {
        if (personas.isEmpty()) {return new String[0];}
            return personas.stream()
                    .filter(Cosechador.class::isInstance)
                    .map(Cosechador.class::cast)
                    .sorted(Comparator.comparingDouble(c -> Arrays.stream(((Cosechador)c).getAsignaciones())
                                    .mapToDouble(CosechadorAsignado::getMontoPesajesImpagos).sum()).reversed())

                    .map(c -> {

                        double imp = Arrays.stream(c.getAsignaciones())
                                .mapToDouble(CosechadorAsignado::getMontoPesajesImpagos)
                                .sum();
                        double pag = Arrays.stream(c.getAsignaciones())
                                .mapToDouble(CosechadorAsignado::getMontoPesajesPagos)
                                .sum();

                        return c.getRut() + "; " +
                                c.getNombre() + "; " +
                                c.getDireccion() + "; " +
                                c.getEmail() + "; " +
                                c.getFechaNacimiento() + "; " +
                                c.getCuadrillas().length + "; " +
                                imp + "; " +
                                pag;
                    })

                    .toArray(String[]::new);

    }

    public String[] listPlanesCosecha() {
        if (planes.isEmpty()) return new String[0];
        return planes.stream().sorted(Comparator
                .comparing((PlanCosecha p) -> p.getCuartel().getCultivo().getEspecie())
                .thenComparing(p -> p.getCuartel().getCultivo().getVariedad())
                ).map(plan -> plan.getId() + ";" +
                        plan.getNombre() + "; " +
                        plan.getInicio() + "; " +
                        plan.getFinEstimado() + "; " +
                        plan.getMetaKilos() + "; " +
                        plan.getPrecioBaseKilo() + "; "+
                        plan.getEstado() + "; " +
                        plan.getCuartel().getId() + "; " +
                        plan.getCuartel().getHuerto().getNombre() + "; " +
                        plan.getCuadrillas().length + "; " +
                        Math.floor(plan.getCumplimientoMeta() * 10)/ 10.0)

                .toArray(String[]::new);
    }


    public String[] listPesajes() {
        if (pesos.isEmpty()) return new String[0];
        return pesos.stream()
                .map(p -> p.getId() + ";" +
                        p.getFechaHora().toLocalDate().toString() + ";" +
                        p.getCosechadorAsignado().getCosechador().getRut().toString() + ";" +
                        p.getCalidad() + ";" +
                        p.getCantidadKg() + ";" +
                        Math.floor(p.getPrecioKg() * 10) / 10.0 + ";" +
                        Math.floor(p.getMonto() * 10) / 10.0 + ";" +
                        ((p.getPagoPesaje() != null) ? p.getPagoPesaje().getFecha().toString() : "Impago"))
                .toArray(String[]::new);
    }


    public String[] listPesajesCosechador(Rut rut)throws GestionHuertosException{
        Cosechador c = findCosechadorByRut(rut).orElseThrow(() -> new GestionHuertosException("No existe cosechador con este Rut"));
        if (c.getAsignaciones().length == 0){throw new GestionHuertosException("Cosechador no posee alguna asignacion a una cuadrilla");}

        return pesos.stream().filter(p -> p.getCosechadorAsignado().getCosechador().getRut().equals(rut)).map(p ->
            p.getId()+";"+
                    p.getFechaHora().toLocalDate() + ";"+
                    p.getCalidad()+ ";" +
                    p.getCantidadKg() + ";" +
                    p.getPrecioKg() + ";" +
                    Math.floor(p.getMonto() * 10)/ 10.0 +";" +
                    (p.getPagoPesaje() != null ? p.getPagoPesaje().getFecha() : "Impago")
        ).toArray(String[]::new);
    }

    public String[] listPagosPesajes(){
        if (pesosPago.isEmpty()){return new String[0];}
        return pesosPago.stream().map(p ->
                p.getId() + "; " +
                        p.getFecha() + "; " +
                        p.getMonto() + "; " +
                        p.getPesajes().length + "; " +
                        //[0] toma el primer pesaje, ya que siempre existira y saca el rut indicado, dado que todos los pesajes
                        //corresponden a un mismo pago pesaje el rut es igual para todos
                        p.getPesajes()[0].getCosechadorAsignado().getCosechador().getRut()
                ).toArray(String[]::new);
    }

    public void readDataFromTextFile() throws IOException, GestionHuertosException {
        try {
            Scanner br = new Scanner(new FileReader("src/InputDataGestionHuertos.txt"));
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

    public void readSystemData() throws GestionHuertosException {
        cultivos.clear();
        personas.clear();
        planes.clear();
        pesosPago.clear();
        huertos.clear();
        pesos.clear();

        Persona[] personaTemp = gestionIO.readPersonas();
        Huerto[] huertoTemp = Arrays.stream(personaTemp)
                .filter(Propietario.class::isInstance)
                .map(Propietario.class::cast).filter(p -> p.getHuertos() != null)
                .flatMap(p -> Arrays.stream(p.getHuertos())).toArray(Huerto[]::new);

        //cultivo con relaciones
        Arrays.stream(huertoTemp)
                .flatMap(h -> h.getCuarteles() == null
                        ? Stream.empty()
                        : Arrays.stream(h.getCuarteles()))
                .map(Cuartel::getCultivo)
                .forEach(cultivos::add);

        Pesaje[] pesosTemp = Arrays.stream(personaTemp).filter(Cosechador.class::isInstance).map(Cosechador.class::cast)
                .filter(c -> c.getAsignaciones() != null)
                .flatMap(c -> Arrays.stream(c.getAsignaciones()))
                .flatMap(c -> Arrays.stream(c.getPesajes())).toArray(Pesaje[]::new);


        //cargar plan cosecha con relaciones evitando duplicados
        Arrays.stream(personaTemp).filter(Supervisor.class::isInstance)
                        .map(Supervisor.class::cast)
                        .filter(s -> s.getCuadrilla() != null).map(Supervisor::getCuadrilla).forEach(c -> {
                            if (findPlanCosechaById(c.getPlanCosecha().getId()).isEmpty()){
                                planes.add(c.getPlanCosecha());
                            }});

        if (pesosTemp != null){
            Arrays.stream(pesosTemp).filter(Pesaje::isPagado).forEach(p -> {
                if (findPagoPesajeById(p.getPagoPesaje().getId()).isEmpty()){
                    pesosPago.add(p.getPagoPesaje());
                }
            });
        }


        huertos.addAll(Arrays.asList(huertoTemp));
        pesos.addAll(Arrays.asList(pesosTemp));
        personas.addAll(Arrays.asList(personaTemp));
        //planes sin relaciones
        planes.addAll(Arrays.asList(gestionIO.readPlanesCosecha()));
        //cultivos sin relaciones
        cultivos.addAll(Arrays.asList(gestionIO.readCultivos()));
    }

    public void saveSystemData() throws GestionHuertosException {



        gestionIO.savePersonas(personas.toArray(new Persona[0]));

        Cultivo[] cultivoSinRelacion = cultivos.stream()
                .filter(c -> c.getCuarteles() == null || c.getCuarteles().length == 0)
                .toArray(Cultivo[]::new);
        gestionIO.saveCultivos(cultivoSinRelacion);

        PlanCosecha[] planSinRelaciones = planes.stream().filter(p -> p.getCuadrillas() == null || p.getCuadrillas().length ==0)
                        .toArray(PlanCosecha[]::new);

        gestionIO.savePlanesCosecha(planSinRelaciones);




    }


    public String[] getCuadrillasDeCosechadorDePlan(Rut rutCos) throws GestionHuertosException {
        Cosechador cos = findCosechadorByRut(rutCos).orElseThrow(() -> new GestionHuertosException("Rut de cosechador inexistente"));

        if (cos.getCuadrillas().length == 0){
            throw new GestionHuertosException("Cosechador sin ninguna asignacion  a una cuadrilla");
        }
        LocalDate hoy = LocalDate.now();
        return Arrays.stream(cos.getAsignaciones()).filter(c ->{return !hoy.isBefore(c.getDesde()) && !hoy.isAfter(c.getHasta());})
                .filter(c -> c.getCuadrilla().getPlanCosecha().getEstado().equals(EstadoPlan.EJECUTANDO))
                .map(c -> c.getCuadrilla().getId() + "; " + c.getCuadrilla().getNombre() + "; " + c.getCuadrilla().getPlanCosecha().getId()).toArray(String[]::new);

    }

    private Optional<Propietario> findPropietarioByRut(Rut rut){
        return personas.stream().filter(pe -> pe instanceof Propietario).map(pe -> (Propietario) pe)
                .filter(pr -> pr.getRut().equals(rut))
                .findFirst();
    }

    private Optional<Cosechador> findCosechadorByRut(Rut rut){
        return personas.stream()
                .filter(pe -> pe instanceof Cosechador)
                .map(pe -> (Cosechador) pe)
                .filter(pr -> pr.getRut().equals(rut))
                .findFirst();
    }

    private Optional<Supervisor> findSupervisorByRut(Rut rut){
        return personas.stream()
                .filter(pe -> pe instanceof Supervisor)
                .map(pe -> (Supervisor) pe)
                .filter(pr -> pr.getRut().equals(rut))
                .findFirst();
    }

    private Optional<Cultivo> findCultivoById(int id){
        return cultivos.stream().filter(c -> c.getId() == id).findFirst();
    }

    private Optional<Huerto> findHuertoByNombre(String nombre){
        return huertos.stream().filter(h -> h.getNombre().equals(nombre)).findFirst();
    }

    private Optional <PlanCosecha> findPlanCosechaById(int id){
        return planes.stream().filter(p -> p.getId() == id).findFirst();
    }

    private Optional <Pesaje> findPesajeById(int id){
        return pesos.stream().filter(p -> p.getId() == id).findFirst();
    }

    private Optional <PagoPesaje> findPagoPesajeById(int id){
        return pesosPago.stream().filter(p -> p.getId() == id).findFirst();
    }

}
