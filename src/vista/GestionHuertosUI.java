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

    private static GestionHuertosUI instance = null;
    public GestionHuertosUI() {}
    public static GestionHuertosUI getInstance() {
        if (instance == null) {
            instance = new GestionHuertosUI();
        }
        return instance;
    }

    public void menu() throws GestionHuertosException {
        int opcion;
        do {
            System.out.println("\n::: MENÚ PRINCIPAL :::\n");
            System.out.println("1. Crear Personas");
            System.out.println("2. Menú Huertos");
            System.out.println("3. Menú Planes de Cosecha");
            System.out.println("4. Menú Listados");
            System.out.println("5. Salir");
            System.out.println("   Opción: ");
            opcion = sc.nextInt();

            while (opcion > 5 || opcion < 1) {
                System.out.println("Error: opcion fuera de rango, ingrese nuevamente: ");
                opcion = sc.nextInt();

            }
            switch (opcion) {
                case 1:
                    creaPersona();
                    break;
                case 2:
                    menuHuertos();
                    break;
                case 3:
                    menuPlanesCosecha();
                    break;
                case 4:
                    menuListados();
                    break;
                case 5:
                    System.out.println("Cerrando programa ...");
                    System.exit(0);
                    break;
            }
        } while (true);
    }//completo

    private void menuHuertos() throws GestionHuertosException {
        int opcion;
        do {
            System.out.println("\n>>> SUBMENU HUERTOD <<<\n");
            System.out.println("1. Crear Cultivos");
            System.out.println("2. Crear Huerto");
            System.out.println("3. Agregar Cuarteles a Huerto");
            System.out.println("4. Cambiar Estado Cuartel");
            System.out.println("5. Volver");
            System.out.println("   Opción: ");
            opcion = sc.nextInt();

            while (opcion > 5 || opcion < 1) {
                System.out.println("Error: opcion fuera de rango, ingrese nuevamente: ");
                opcion = sc.nextInt();

            }
            switch (opcion){
                case 1:
                    creaCultivo();
                    break;
                case 2:
                    creaHuerto();
                    break;
                case 3:
                    agregaCuartelesAHuerto();
                    break;
                case 4:
                    cambiaEstadoCuartel();
                    break;
                case 5:
                    System.out.println("Volviendo al menu ...");
                    menu();
                    break;

            }
        } while (opcion != 5);
    }//completo

    private void menuPlanesCosecha() throws GestionHuertosException {
        int opcion;
        do {
            System.out.println("\n>>> SUBMENU PLANES DE COSECHA <<<\n");
            System.out.println("1. Crear Plan de Cosecha");
            System.out.println("2. Cambiar Estado de Plan");
            System.out.println("3. Agregar Cuadrillas a Plan");
            System.out.println("4. Agregar Cosechadores a Cuadrilla");
            System.out.println("5. Agregar Pesaje a Cosechador");
            System.out.println("6. Pagar Pesajes Impagos de Cosechador");
            System.out.println("7. Volver");
            System.out.println("  Opción: ");
            opcion = sc.nextInt();

            while (opcion > 7 || opcion < 1) {
                System.out.println("Error: opcion fuera de rango, ingrese nuevamente: ");
                opcion = sc.nextInt();

            }
            switch (opcion) {
                case 1:
                    creaPlanDeCosecha();
                    break;
                case 2:
                    cambiaEstadoPlan();
                    break;
                case 3:
                    agregaCuadrillasAPlan();
                    break;
                case 4:
                    asignaCosechadoresAPlan();
                    break;
                case 5:
                    agregaPesajeACosechador();
                    break;
                case 6:
                    pagaPesajesPendientesACosechador();
                case 7:
                    System.out.println("Volviendo al menu ...");
                    menu();
                    break;

            }
        } while (opcion!= 5);
    }//completo

    private void menuListados() throws GestionHuertosException {
        int opcion = 0;
        do {
            System.out.println("\n>>> SUBMENU LISTADOS <<<\n");
            System.out.println("1. Listado de Propietarios");
            System.out.println("2. Listado de Supervisadores");
            System.out.println("3. Listado de Cosechadores");
            System.out.println("4. Listado de Cultivos");
            System.out.println("5. Listado de Huertos");
            System.out.println("6. Listado de Planes de Cosecha");
            System.out.println("7. Listado Pesajes");
            System.out.println("8. Listado Pesajes de un Cosechador");
            System.out.println("9. Listado de pagos");
            System.out.println("10. Volver");
            opcion = sc.nextInt();
            while (opcion > 10 || opcion < 1) {
                System.out.println("Error: opcion fuera de rango, ingrese nuevamente: ");
                opcion = sc.nextInt();
            }

            switch (opcion) {
                case 1:
                    listaPropietarios();
                    break;
                case 2:
                    listaSupervisadores();
                    break;
                case 3:
                    listaCosechadores();
                    break;
                case 4:
                    listaCultivos();
                    break;
                case 5:
                    listaHuertos();
                    break;
                case 6:
                    listaPlanesCosecha();
                    break;
                case 7:
                    listaPesajes();
                    break;
                case 8:
                    listaPesajesCosechador();
                    break;
                case 9:
                    listaPagosPesajes();
                    break;
                case 10:
                    System.out.println("Volviendo al menu ...");
                    menu();
                    break;
            }
        }while (opcion !=10);
    }//completo

    private void creaPersona() throws GestionHuertosException{
       try{
               System.out.println("Creando una persona . . .");
               System.out.print("Rol persona (1=Propietario, 2=Supervisor, 3=Cosechador): ");
               int opcion = sc.nextInt();
               System.out.print("Rut: ");
               Rut rut = new Rut(sc.next());
               System.out.print("Nombre: ");
               String nombre = sc.next();
               System.out.print("Email: ");
               String email = sc.next();
               System.out.print("Direccion: ");
               String direccion = sc.next();

               switch (opcion) {
                   case 1:
                       try {
                           System.out.print("Direccion Comercial: ");
                           String direcCome = sc.next();
                           ControlProduccion.createPropietario(rut, nombre, email, direccion, direcCome);
                           System.out.println("\nPropietario creado exitosamente");
                       }catch (GestionHuertosException e){
                           System.out.println(e.getMessage());
                       }
                       break;
                   case 2:
                       try{
                           System.out.print("Profesion: ");
                           String prof = sc.next();
                           ControlProduccion.createSupervisor(rut, nombre, email, direccion, prof);
                           System.out.println("\nSupervisor creado exitosamente");
                       }catch(GestionHuertosException e){
                           System.out.println(e.getMessage());
                       }

                       break;
                   case 3:
                       try{
                           System.out.print("Fecha nacimiento (dd/mm/aaaa): )");
                           DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                           LocalDate nacimiento = LocalDate.parse(sc.next(), formato);
                           ControlProduccion.createCosechador(rut, nombre, email, direccion, nacimiento);
                           System.out.println("\nCosechador creado exitosamente");
                       }catch (GestionHuertosException e){
                           System.out.println(e.getMessage());
                       }
                       break;
               }
       }catch (InputMismatchException e){
           System.out.println("Error: Entrada inválida en uno o más datos de entrada");
       }

    }//COMPLETADO

    private void creaCultivo() {
        try{
            System.out.println("Creando un Cultivo . . .");
            System.out.print("Identificacion: ");
            int identificacion = sc.nextInt();
            System.out.print("Especie: ");
            String especie = sc.next();
            System.out.print("Variedad: ");
            String variedad = sc.next();
            System.out.print("Rendimiento: ");
            float rendimiento = sc.nextFloat();

            ControlProduccion.createCultivo(identificacion, especie, variedad, rendimiento);
            System.out.println("Cultivo creado exitosamente");

        }catch (InputMismatchException e){
           System.out.println("Error: Entrada inválida en uno o más datos de entrada");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }
    }//COMPLETADO

    private void creaHuerto() {
       try{
           System.out.println("Creando un huerto ...");
           System.out.print("Nombre: ");
           String nombre = sc.next();
           System.out.print("Superficie: ");
           float superficie = sc.nextFloat();
           System.out.print("Ubicacion: ");
           String ubicacion = sc.next();
           System.out.print("Rut propietario: ");
           Rut rutPropietario = new Rut(sc.next());

           ControlProduccion.createHuerto(nombre, superficie, ubicacion, rutPropietario);
           System.out.println("Huerto creado exitosamente \n");

       } catch (InputMismatchException e) {
           System.out.println("Error: Entrada inválida en uno o más datos de entrada");
       } catch (GestionHuertosException e){
           System.out.println(e.getMessage());
       }
    }//COMPLETADO

    private void agregaCuartelesAHuerto() {
      try{
          System.out.println("Agregando cuarteles un huerto...");
          System.out.print("Nombre del Huerto: ");
          String nombre = sc.next();
          System.out.print("Nro. de cuarteles: ");
          int nroCuarteles = sc.nextInt();

          for (int i = 0; i < nroCuarteles; i++) {
              System.out.print("\nId cuartel: ");
              int idCuartel = sc.nextInt();
              System.out.print("Superficie cuartel: ");
              float superficieCuartel = sc.nextFloat();
              System.out.print("Id cultivo del cuartel: ");
              int idCultivo = sc.nextInt();

              try {
                  ControlProduccion.addCuartelToHuerto(nombre, idCuartel, superficieCuartel, idCultivo);
                  System.out.println("Cuartel agregado exitosamente al huerto.");
              } catch (GestionHuertosException e) {
                  System.out.println("Error al agregar cuartel: " + e.getMessage());
              }
          }
      }catch (InputMismatchException e){
          System.out.println("Error: Entrada inválida en uno o más datos de entrada");
      }
    }

    private void cambiaEstadoCuartel() {}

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

            try{
                System.out.println("Plan de cosecha creado exitosamente");
                System.out.println("Nro. de cuadrillas: ");
                int cuadrillas = sc.nextInt();
                for (int i = 0; i < cuadrillas; i++) {
                    System.out.println("Id cuadrilla: ");
                    int idCuadrilla = sc.nextInt();
                    System.out.println("Nombre cuadrilla: ");
                    String nombreCuadrilla = sc.next();
                    System.out.println("utilidades.Rut supervisor: ");
                    Rut rut = new Rut(sc.next());
                    ControlProduccion.addCuadrillaToPlan(idPlan, idCuadrilla, nombreCuadrilla, rut);
                }
            }catch (GestionHuertosException i){
                System.out.println(i.getMessage());
            }
            System.out.println("modelo.Cuadrilla agregada exitosamente al plan de cosecha");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }

    }

    private void cambiaEstadoPlan() {}

    private void agregaCuadrillasAPlan() {}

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
                Rut rut = new Rut(sc.next());
                ControlProduccion.addCosechadorToCuadrilla(idPlan, idCuadrilla, fechaInicioAsignacion, fechaTerminoAsignacion, metaKilos, rut);
            }catch (GestionHuertosException e){
                System.out.println(e.getMessage());
            }
            System.out.println("modelo.Cosechador asignado exitosamente a una cuadrilla del plan de cosecha");
        }
    }

    private void agregaPesajeACosechador() {}

    private void pagaPesajesPendientesACosechador() {}

    private void listaPropietarios() {}

    private void listaSupervisadores() {}

    private void listaCosechadores() {}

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

    }

    private void listaPagosPesajes() {}


    private void listaPersonas() {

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
}

