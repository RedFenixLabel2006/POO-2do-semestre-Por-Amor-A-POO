package vista;

import controlador.ControlProduccion;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;
import utilidades.*;

//Creado por Edgar Y Felipe

public class GestionHuertosUI {
    private Scanner sc = new Scanner(System.in);
    ControlProduccion ControlProduccion = new ControlProduccion();

    public static void main(String[] args) throws GestionHuertosException {
        GestionHuertosUI gApp = new GestionHuertosUI();
        gApp.sc.useDelimiter("[\n]");
        gApp.menu();

    }

    private void menu() throws GestionHuertosException {
        int opcion;
        do {

            System.out.println("");
            System.out.println(" *** Sistema de Gestion de Huertos ***");
            System.out.println("MENÚ DE OPCIONES");
            System.out.println("1. Crear Persona");
            System.out.println("2. Crear modelo.Cultivo");
            System.out.println("3. Crear modelo.Huerto");
            System.out.println("4. Crear Plan de Cosecha");
            System.out.println("5. Asignar Cosechadores a Plan");
            System.out.println("6. Listar Cultivos");
            System.out.println("7. Listar Huertos");
            System.out.println("8. Listar Personas");
            System.out.println("9. Listar Planes de Cosecha");
            System.out.println("10. Salir");
            System.out.println("   Opción: ");
            opcion = sc.nextInt();

            while (opcion > 10 || opcion < 1) {
                System.out.println("Error: opcion fuera de rango, ingrese nuevamente: ");
                opcion = sc.nextInt();

            }
            switch (opcion) {
                case 1:
                    creaPersona();
                    break;
                case 2:
                    creaCultivo();
                    break;
                case 3:
                    creaHuertos();
                    break;
                case 4:
                    creaPlanDeCosecha();
                    break;
                case 5:
                    asignaCosechadoresAPlan();
                    break;
                case 6:
                    listaCultivos();
                    break;
                case 7:
                    listaHuertos();
                    break;
                case 8:
                    listaPersonas();
                    break;
                case 9:
                    listaPlanesCosecha();
                    break;
                case 10:
                    System.out.println("Cerrando programa ...");
                    System.exit(0);
                    break;
            }
        } while (opcion != 10);
    }

    private void creaPersona() throws GestionHuertosException{
        try{
            System.out.println("Creando una persona . . .");
            System.out.println("Rol persona (1=modelo.Propietario, 2=modelo.Supervisor, 3=modelo.Cosechador): ");
            int opcion = sc.nextInt();
            System.out.println("utilidades.Rut: ");
            Rut rut = Rut.of(sc.next());
            System.out.println("Nombre: ");
            String nombre = sc.next();
            System.out.println("Email: ");
            String email = sc.next();
            System.out.println("Direccion: ");
            String direccion = sc.next();
            switch (opcion) {
                case 1:
                    try {
                        System.out.println("Direccion Comercial : ");
                        String direcCome = sc.next();
                        ControlProduccion.createPropietario(rut, nombre, email, direccion, direcCome);
                    }catch (InputMismatchException e){
                        System.out.println("Dato invalido");
                    } catch (GestionHuertosException e){
                        System.out.println(e.getMessage());
                    }
                    System.out.println("modelo.Propietario creado exitosamente");
                    break;
                case 2:
                    try{
                        System.out.println("Profesion: ");
                        String prof = sc.next();
                        ControlProduccion.createSupervisor(rut, nombre, email, direccion, prof);
                    }catch (InputMismatchException e){
                        System.out.println("Dato invalido");
                    } catch(GestionHuertosException e){
                        System.out.println(e.getMessage());
                    }
                    System.out.println("modelo.Supervisor creado exitosamente");
                    break;
                case 3:
                    try{
                        System.out.println("Fecha nacimiento (dd/MM/yyyy): )");
                        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        LocalDate nacimiento = LocalDate.parse(sc.next(), formato);
                        ControlProduccion.createCosechador(rut, nombre, email, direccion, nacimiento);
                    }catch (InputMismatchException e){
                        System.out.println("Dato invalido");
                    } catch (GestionHuertosException e){
                        System.out.println(e.getMessage());
                    }
                    System.out.println("modelo.Cosechador creado exitosamente");
                    break;
            }
        }catch (InputMismatchException e){
            System.out.println("Dato invalido");
        }
    }

    private void creaCultivo() {
        try{
            System.out.println("Creando una modelo.Cultivo . . .");
            System.out.println("Identificacion: ");
            int identificacion = sc.nextInt();
            System.out.println("Especie: ");
            String especie = sc.next();
            System.out.println("Variedad: ");
            String variedad = sc.next();
            System.out.println("Rendimiento: ");
            float rendimiento = sc.nextFloat();
            ControlProduccion.createCultivo(identificacion, especie, variedad, rendimiento);
        }catch (InputMismatchException e){
            System.out.println("Dato invalido");
        } catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }
        System.out.println("modelo.Cultivo creado exitosamente");
    }

    private void creaHuertos() {

        System.out.println("Creando un huerto ...");
        System.out.print("Nombre: ");
        String nombre = sc.next();
        System.out.print("Superficie: ");
        float superficie = sc.nextFloat();
        System.out.print("Ubicacion: ");
        String ubicacion = sc.next();
        System.out.print("utilidades.Rut propietario: ");
        Rut rutPropietario = new Rut(sc.next());

        if (ControlProduccion.createHuerto(nombre, superficie, ubicacion, rutPropietario)) {
            System.out.println("modelo.Huerto creado exitosamente \n");

            System.out.println("Agregando cuarteles al huerto");
            System.out.print("Nro. de cuarteles: ");
            int nroCuarteles = sc.nextInt();

            for (int i = 0; i < nroCuarteles; i++) {
                System.out.print("Id cuartel: ");
                int idCuartel = sc.nextInt();
                System.out.print("Superficie cuartel: ");
                float superficieCuartel = sc.nextFloat();
                System.out.print("Id cultivo del cuartel: ");
                int idCultivo = sc.nextInt();
                if (ControlProduccion.addCuartelToHuerto(nombre, idCuartel, superficieCuartel, idCultivo)) {
                    System.out.print("modelo.Cuartel agregado exitosamente al huerto\n");
                } else{
                    System.out.println("No se pudo agregar el cuartel");
                }
            }

        } else {
            System.out.println("El huerto no se pudo crear");
        }


    }

    private void creaPlanDeCosecha() {
        try{

            System.out.println("Creando un plan de cosecha . . .");
            System.out.println("Id del plan: ");
            int idPlan = sc.nextInt();
            System.out.println("Nombre del plan: ");
            String nombrePlan = sc.nextLine();
            sc.next();
            System.out.println("Fecha de inicio (dd/MM/yyyy): ");
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaInicio = LocalDate.parse(sc.next(),formato);
            System.out.println("Fecha de termino (dd/MM/yyyy): ");
            LocalDate fechaTermino = LocalDate.parse(sc.next(),formato);
            System.out.println("Meta (Kilos): ");
            double metaKilos = sc.nextDouble();
            System.out.println("Precio base por kilo: ");
            float precioBasePorKilo = sc.nextFloat();
            System.out.println("Nombre huerto");
            String nombreHuerto = sc.next();
            System.out.println("Id cuartel");
            int cuartel = sc.nextInt();
            ControlProduccion.createPlanCosecha(idPlan, nombrePlan, fechaInicio, fechaTermino, metaKilos, precioBasePorKilo, nombreHuerto, cuartel);
        }catch (InputMismatchException e){
            System.out.println("Dato invalido");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }

    }
    private void agregaCuadrillasAPlan(){
        //addCuadrillaToPlan
        try{
            System.out.println("Agregando cuadrillas del plan de cosecha . . .");
            System.out.println("Id del plan: ");
            int idP = sc.nextInt();
            int veces =  sc.nextInt();
            for(int i = 0; i < veces; i++){
                System.out.println("Id cuadrilla: ");
                int idCuadrilla = sc.nextInt();
                System.out.println("Nombre del cuadrilla: ");
                String nombreCuadrilla = sc.next();
                System.out.println("Rut supervisor: ");
                String rutSupervisor = sc.next();
                Rut rut = Rut.of(rutSupervisor);
                ControlProduccion.addCuadrillaToPlan(idP, idCuadrilla, nombreCuadrilla, rut);
            }
        }catch(InputMismatchException e){
            System.out.println("Dato invalido");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }
    }

    private void asignaCosechadoresAPlan() {
        System.out.println("Indique Id del plan a asignar: ");
        int idPlan = sc.nextInt();
        System.out.println("Id cuadrilla:  ");
        int idCuadrilla = sc.nextInt();
        System.out.println("Nro. cosechador a asignar: ");
        int nroCosecha = sc.nextInt();
        for (int i = 0; i < nroCosecha; i++) {
            try{
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                System.out.println("Fecha de inicio asignacion (dd/mm/yyyy): ");
                LocalDate fechaInicioAsignacion = LocalDate.parse(sc.next(),formato);
                System.out.println("Fecha de termino asignacion (dd/mm/yyyy): ");
                LocalDate fechaTerminoAsignacion = LocalDate.parse(sc.next(),formato);
                System.out.println("Meta (Kilos): ");
                Double metaKilos = sc.nextDouble();
                System.out.println("utilidades.Rut cosechador: ");
                Rut rut = Rut.of(sc.next());
                ControlProduccion.addCosechadorToCuadrilla(idPlan, idCuadrilla, fechaInicioAsignacion, fechaTerminoAsignacion, metaKilos, rut);
            }catch (GestionHuertosException e){
                System.out.println(e.getMessage());
            }
            System.out.println("modelo.Cosechador asignado exitosamente a una cuadrilla del plan de cosecha");
        }
    }

    private void listaCultivos() {
        String[] listaCultivos = ControlProduccion.listCultivos();
        if (listaCultivos.length == 0) {
            System.out.println("No se encontraron cultivos registrados");
        } else {
            System.out.println("LISTADO DE CULTIVOS");
            System.out.println("-------------------");
            System.out.printf("%-5s %-10s %-15s %-12s %-15s%n", "Id", "Especie", "Variedad", "Rendimiento", "Nro. cuarteles");

            for (String c : listaCultivos) {
                String[] cPartes = c.split(";");
                System.out.printf("%-5s %-10s %-15s %-12s %-15s%n", cPartes[0], cPartes[1], cPartes[2], cPartes[3], cPartes[4]);
            }

        }
    }

    private void listaHuertos() {
        String[] listaHuertos = ControlProduccion.listHuertos();
        if (listaHuertos.length == 0) {
            System.out.println("No se encontraron cultivos registrados");
        } else {
            System.out.println("LISTADO DE HUERTOS");
            System.out.println("-------------------");
            System.out.printf("%-25s %-12s %-30s %-15s %-25s %-15s%n", "Nombre", "Superficie", "Ubicación", "Rut propietario", "Nombre propietario", "Nro. cuarteles");
            for (String h : listaHuertos) {
                String[] hPartes = h.split(";");
                System.out.printf("%-25s %-12s %-30s %-15s %-25s %-15s%n", hPartes[0], hPartes[1], hPartes[2], hPartes[3], hPartes[4], hPartes[5]);
            }

        }
    }

    private void listaPropietarios() {
        System.out.println("LISTADO DE PROPIETARIOS");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-15s %-25s %-20s %-28s %-25s %-5s%n",
                "utilidades.Rut", "Nombre", "Dirección", "email", "Dirección comercial", "Nro. huertos");
        String[] propietarios = ControlProduccion.listPropietarios();
        for (String pr : propietarios) {
            String[] datosP = pr.split(";");
            if (datosP[5] == null || datosP.length < 5) {
                datosP[5] = "0";
            }
            System.out.printf("%-15s %-25s %-20s %-28s %-25s %-5s%n",
                    datosP[0], datosP[1], datosP[2], datosP[3], datosP[4], datosP[5]);
        }
        System.out.println();
    }

    private void listaSupervisores() {
        System.out.println("LISTADO DE SUPERVISORES");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                "utilidades.Rut", "Nombre", "Dirección", "email", "Profesión", "Nombre cuadrilla");
        String[] supervisores = ControlProduccion.listSupervisores();
        for (String s : supervisores) {
            String[] datosS = s.split(";");
            if (datosS[5] == null || datosS.length < 5) {
                datosS[5] = "S/A";
            }
            System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                    datosS[0], datosS[1], datosS[2], datosS[3], datosS[4], datosS[5]);
        }

        System.out.println();
    }

    private void listaCosechadores() {
        System.out.println("LISTADO DE COSECHADORES");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                "utilidades.Rut", "Nombre", "Dirección", "email", "Fecha nacimiento", "Nro. cuadrillas");
        String[] cosechadores = ControlProduccion.listCosechadores();
        for (String c : cosechadores) {
            String[] datos = c.split(";");
            if (datos[5] == null) {
                datos[5] = "0";
            }
            System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                    datos[0], datos[1], datos[2], datos[3], datos[4], datos[5]);
        }


    }

    private void listaPlanesCosecha() {
        String[] listaPlanes = ControlProduccion.listPlanesCosecha();

        if (listaPlanes.length == 0) {
            System.out.println("No se encontraron planes de cosecha registrados");
        } else {
            System.out.println("LISTADO DE PLANES DE COSECHA");
            System.out.println("----------------------------");

            System.out.printf("%-6s %-15s %-12s %-12s %-10s %-15s %-12s %-10s %-20s %-15s%n",
                    "Id", "Nombre", "Fecha inicio", "Fecha término", "Meta (kg)", "Precio base (kg)",
                    "Estado", "Id cuartel", "Nombre huerto", "Nro. cuadrillas");

            for (String p : listaPlanes) {
                String[] partes = p.split(";");
                System.out.printf("%-6s %-15s %-12s %-12s %-10s %-15s %-12s %-10s %-20s %-15s%n", partes[0], partes[1], partes[2], partes[3], partes[4], partes[5], partes[6], partes[7], partes[8], partes[9]);
            }
        }
    }
    private void listaPesajes(){
        String[] listaPesajes = ControlProduccion.listPesajes();
        if (listaPesajes.length == 0) {
            System.out.println("No se encontraron pesajes registrados");
        }
        else {
            System.out.println("LISTADO DE PESAJES");
            System.out.println("-----------------------------");
            System.out.printf("%-4s %-12s %-15s %-12s %-6s %-10s %-12s %-12s%n",
                    "Id", "Fecha", "Rut Cosechador", "Calidad", "Kg",
                    "Precio $", "Monto $", "Pagado el");
            for (String p : listaPesajes) {
                String[] partes = p.split(";");
                 if(partes[7].equals(null)){
                     partes[7] = "Impago";
                 }
                System.out.printf("%-4s %-12s %-15s %-12s %-6s %-10s %-12s %-12s%n",
                        partes[0], partes[1], partes[2], partes[3], partes[4],
                        partes[5], partes[6], partes[7]);
            }
        }
    }
    private void listaPesajesCosechador() throws GestionHuertosException {
        try{
            System.out.println("Ingrese el rut del cosechador (Sin puntos)");
            String rut = sc.next();
            Rut rutR = Rut.of(rut);
            String[] listaPesajes = ControlProduccion.listPesajesCosechador(rut);
            if (listaPesajes.length == 0) {
                System.out.println("No se encontraron pesajes registrados");
            }else{
                System.out.println("LISTADO DE PESAJES");
                System.out.println("-----------------------------");
                System.out.printf("%-4s %-12s %-12s %-10s %-10s %-12s %-12s%n",
                        "Id", "Fecha", "Calidad", "Cantidad Kg", "Precio $",
                        "Monto $", "Pagado el");
                for(String p : listaPesajes){
                    String[] partes = p.split(";");
                    if(partes[6].equals(null)){
                        partes[6] = "Impago";
                    }
                    System.out.printf("%-4s %-12s %-12s %-10s %-10s %-12s %-12s%n",
                            partes[0], partes[1], partes[2], partes[3], partes[4],
                            partes[5], partes[6]);
                }
            }
        }catch(InputMismatchException e){
            System.out.println("Rut ingresado invalido");
        }

    }

}

