package vista;

import controlador.ControladorProduccion;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;
import utilidades.*;

//Creado por Edgar Y Felipe

public class GestionHuertosUI {
    private Scanner sc = new Scanner(System.in);
    ControladorProduccion ControlProduccion = ControladorProduccion.getInstancia();
    private static GestionHuertosUI instance = null;
    private GestionHuertosUI() {

    }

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
            opcion = leeIntNoNegativo();
            while (opcion > 5 || opcion < 1) {
                System.out.println("Error: opcion fuera de rango, ingrese nuevamente: ");
                opcion = leeIntNoNegativo();
            }
            switch (opcion) {
                case 1: creaPersona();break;
                case 2: menuHuertos();break;
                case 3: menuPlanesCosecha();break;
                case 4: menuListados();break;
                case 5:
                    System.out.println("Cerrando programa ...");
                    System.exit(0);
                    break;
            }
        } while (true);
    }

    private void menuHuertos() throws GestionHuertosException {
        int opcion;
        do {
            System.out.println("\n>>> SUBMENU HUERTO <<<\n");
            System.out.println("1. Crear Cultivos");
            System.out.println("2. Crear Huerto");
            System.out.println("3. Agregar Cuarteles a Huerto");
            System.out.println("4. Cambiar Estado Cuartel");
            System.out.println("5. Volver");
            System.out.println("   Opción: ");
            opcion = leeIntNoNegativo();

            while (opcion > 5 || opcion < 1) {
                System.out.println("Error: opcion fuera de rango, ingrese nuevamente: ");
                opcion = leeIntNoNegativo();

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
    }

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
            opcion = leeIntNoNegativo();

            while (opcion > 7 || opcion < 1) {
                System.out.println("Error: opcion fuera de rango, ingrese nuevamente: ");
                opcion = leeIntNoNegativo();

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
    }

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
            opcion = leeIntNoNegativo();
            while (opcion > 10 || opcion < 1) {
                System.out.println("Error: opcion fuera de rango, ingrese nuevamente: ");
                opcion = leeIntNoNegativo();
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
    }

    private void creaPersona() {
       try{
           System.out.println("Creando una persona . . .");
           System.out.print("Rol persona (1=Propietario, 2=Supervisor, 3=Cosechador): ");
           int opcion = leeIntNoNegativo();
           while (opcion>3 || opcion <1){
               System.out.println("Error: opcion fuera de rango, ingrese nuevo: ");
               leeDoubleNoNegativo();
           }
           System.out.print("Rut: ");
           Rut rut =  verificadorRut();
           System.out.print("Nombre: ");
           String nombre = leeStringNoVacio();
           System.out.print("Email: ");
           String email = leeStringNoVacio();
           System.out.print("Direccion: ");
           String direccion = leeStringNoVacio();

           switch (opcion) {
                   case 1:
                       System.out.print("Direccion Comercial: ");
                       String direcCome = leeStringNoVacio();
                       ControlProduccion.createPropietario(rut, nombre, email, direccion, direcCome);
                       System.out.println("\nPropietario creado exitosamente");
                       break;
                   case 2:
                       System.out.print("Profesion: ");
                       String prof = leeStringNoVacio();
                       ControlProduccion.createSupervisor(rut, nombre, email, direccion, prof);
                       System.out.println("\nSupervisor creado exitosamente");
                      break;
                   case 3:
                       System.out.print("Fecha nacimiento (dd/mm/aaaa): )");
                       LocalDate nacimiento = leeFechaValida();
                       ControlProduccion.createCosechador(rut, nombre, email, direccion, nacimiento);
                       System.out.println("\nCosechador creado exitosamente");
                       break;
               }
       }catch (InputMismatchException e){
           System.out.println("Error: Entrada inválida en uno o más datos de entrada");
       }catch (GestionHuertosException e){
           System.out.println(e.getMessage());
       }

    }

    private void creaCultivo() {
        try{
            System.out.println("Creando un Cultivo . . .");
            System.out.print("Identificacion: ");
            int identificacion = leeIntNoNegativo();
            System.out.print("Especie: ");
            String especie = leeStringNoVacio();
            System.out.print("Variedad: ");
            String variedad = leeStringNoVacio();
            System.out.print("Rendimiento: ");
            float rendimiento =leeFloatNoNegativo();

            ControlProduccion.createCultivo(identificacion, especie, variedad, rendimiento);
            System.out.println("Cultivo creado exitosamente");

        }catch (InputMismatchException e){
           System.out.println("Error: Entrada inválida en uno o más datos de entrada");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }
    }

    private void creaHuerto() {
       try{
           System.out.println("Creando un huerto ...");
           System.out.print("Nombre: ");
           String nombre = leeStringNoVacio();
           System.out.print("Superficie: ");
           float superficie = leeFloatNoNegativo();
           System.out.print("Ubicacion: ");
           String ubicacion = leeStringNoVacio();
           System.out.print("Rut propietario: ");
           Rut rutPropietario = verificadorRut();

           ControlProduccion.createHuerto(nombre, superficie, ubicacion, rutPropietario);
           System.out.println("Huerto creado exitosamente \n");

       } catch (InputMismatchException e) {
           System.out.println("Error: Entrada inválida en uno o más datos de entrada");
       } catch (GestionHuertosException e){
           System.out.println(e.getMessage());
       }
    }

    private void agregaCuartelesAHuerto() {
      try{
          System.out.println("Agregando cuarteles un huerto...");
          System.out.print("Nombre del Huerto: ");
          String nombre = leeStringNoVacio();
          System.out.print("Nro. de cuarteles: ");
          int nroCuarteles = leeIntNoNegativo();

          for (int i = 0; i < nroCuarteles; i++) {
              System.out.print("\nId cuartel: ");
              int idCuartel = leeIntNoNegativo();
              System.out.print("Superficie cuartel: ");
              float superficieCuartel = leeFloatNoNegativo();
              System.out.print("Id cultivo del cuartel: ");
              int idCultivo = leeIntNoNegativo();

                  ControlProduccion.addCuartelToHuerto(nombre, idCuartel, superficieCuartel, idCultivo);
                  System.out.println("Cuartel agregado exitosamente al huerto.");


          }
      }catch (InputMismatchException e){
          System.out.println("Error: Entrada inválida en uno o más datos de entrada");
      }catch (GestionHuertosException e) {
          System.out.println("Error al agregar cuartel: " + e.getMessage());
      }
    }

    private void cambiaEstadoCuartel() {
        try{
            System.out.println("Cambiando estado de un cuartel...");
            System.out.print("Id cuartel: ");
            int idCuartel = leeIntNoNegativo();
            System.out.print("Nombre del huerto: ");
            String nombreHuerto = leeStringNoVacio();
            System.out.println("Nuevo Estado de Cuartel: [1=Reposo invernal, 2=Floracion, 3=Cuaja, 4=Fructificacion, 5=Maduracion, 6=Cosecha, 7=Postcosecha] ");
            int numE = leeIntNoNegativo();
            EstadoFenologico estado;
            switch (numE){
                case 1:estado = EstadoFenologico.REPOSO_INVERNAL;break;
                case 2:estado = EstadoFenologico.FLORACION;break;
                case 3:estado = EstadoFenologico.CUAJA;break;
                case 4:estado = EstadoFenologico.FRUCTIFICACION;break;
                case 5:estado = EstadoFenologico.MADURACION;break;
                case 6:estado = EstadoFenologico.COSECHA;break;
                case 7:estado = EstadoFenologico.POSTCOSECHA;break;
                default:
                    System.out.println("Opcion no valida");
                    return;
            }
            ControlProduccion.changeEstadoCuartel(nombreHuerto, idCuartel, estado);
            System.out.println("Estado del cuartel cambiado exitosamente");
        }catch (InputMismatchException e){
            System.out.println("Error: En una o mas datos de entrada");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }

    }

    private void creaPlanDeCosecha() {
        try{
            System.out.println("Creando un plan de cosecha . . .");
            System.out.print("Id del plan: ");
            int idPlan = leeIntNoNegativo();
            System.out.print("Nombre del plan: ");
            String nombrePlan = leeStringNoVacio();

            System.out.print("Fecha de inicio (dd/mm/aaaa): ");
            LocalDate fechaInicio = leeFechaValida();

            System.out.print("Fecha de termino (dd/mm/aaaa): ");
            LocalDate fechaTermino = leeFechaValida();

            System.out.print("Meta (Kilos): ");
            double metaKilos = leeDoubleNoNegativo();
            System.out.print("Precio base por kilo: ");
            float precioBasePorKilo = leeFloatNoNegativo();
            System.out.print("Nombre huerto: ");
            String nombreHuerto = leeStringNoVacio();
            System.out.print("Id cuartel: ");
            int cuartel = leeIntNoNegativo();

            ControlProduccion.createPlanCosecha(idPlan, nombrePlan, fechaInicio, fechaTermino, metaKilos, precioBasePorKilo, nombreHuerto, cuartel);
            System.out.println("Plan de cosecha creado exitosamente");

        }catch (InputMismatchException e){
            System.out.println("Error: En una o mas datos de entrada");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }
    }

    private void cambiaEstadoPlan() {
        try{
            System.out.println("Cambiando el estado de un plan...");
            System.out.print("Id Plan: ");
            int idPlan = leeIntNoNegativo();
            System.out.print("Nuevo Estado del plan: [1=Planificado, 2=Ejecutando, 3=Cerrado, 4=Cancelado] ");
            int numEstado = leeIntNoNegativo();
            EstadoPlan estadoPlan;
            switch (numEstado){
                case 1: estadoPlan = EstadoPlan.PLANIFICADO;break;
                case 2: estadoPlan = EstadoPlan.EJECUTANDO;break;
                case 3: estadoPlan = EstadoPlan.CERRADO;break;
                case 4: estadoPlan = EstadoPlan.CANCELADO;break;
                default:
                    System.out.println("Opcion no valida");
                    return;
            }

            ControlProduccion.changeEstadoPlan(idPlan, estadoPlan);
            System.out.println("Estado del cuartel cambiado exitosamente");

        }catch (InputMismatchException e){
            System.out.println("Error: En una o mas datos de entrada");
        }catch(GestionHuertosException e){
            System.out.println(e.getMessage());
        }
    }

    private void agregaCuadrillasAPlan() {
        try{
            System.out.println("Agregando un cuadrillas a un plan de cosecha...");
            System.out.print("Id del plan: ");
            int idPlan = leeIntNoNegativo();
            System.out.print("Nro. de cuadrillas: ");
            int cuadrillas = leeIntNoNegativo();
            System.out.println();
            for (int i = 0; i < cuadrillas; i++) {
                System.out.println("Id cuadrilla: ");
                int idCuadrilla = leeIntNoNegativo();
                System.out.println("Nombre cuadrilla: ");
                String nombreCuadrilla = leeStringNoVacio();
                System.out.println("Rut supervisor: ");
                Rut rut = verificadorRut();

                ControlProduccion.addCuadrillaToPlan(idPlan, idCuadrilla, nombreCuadrilla, rut);
                System.out.println("Cuadrilla agregada exitosamente al plan de cosecha");
            }
        }catch (InputMismatchException e){
            System.out.println("Error: En una o mas datos de entrada");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }

    }
    
    private void asignaCosechadoresAPlan() {
        try {
        System.out.println("Asignando cosechadores a un plan de cosecha...");
        System.out.print("Id del plan: ");
        int idPlan = leeIntNoNegativo();
        System.out.print("Id cuadrilla:  ");
        int idCuadrilla = leeIntNoNegativo();
        System.out.print("Nro. cosechador a asignar: ");
        int nroCosecha = leeIntNoNegativo();
        System.out.println();
        for (int i = 0; i < nroCosecha; i++) {

                System.out.println("Fecha de inicio asignacion (dd/mm/yyyy): ");
                LocalDate fechaInicioAsignacion = leeFechaValida();
                System.out.println("Fecha de termino asignacion (dd/mm/yyyy): ");
                LocalDate fechaTerminoAsignacion = leeFechaValida();
                System.out.println("Meta (Kilos): ");
                Double metaKilos = leeDoubleNoNegativo();
                System.out.println("Rut cosechador: ");
                Rut rut = verificadorRut();
                ControlProduccion.addCosechadorToCuadrilla(idPlan, idCuadrilla, fechaInicioAsignacion, fechaTerminoAsignacion, metaKilos, rut);
                System.out.println("Cosechador asignado exitosamente a una cuadrilla del plan de cosecha");
        }
    }catch (InputMismatchException e){
        System.out.println("Error: En una o mas datos de entrada");
    }catch (GestionHuertosException e){
        System.out.println(e.getMessage());
    }
    }

    private void agregaPesajeACosechador() {
        try{
            System.out.println("Agregando Pesaje a un cosechador...");
            System.out.print("Id pesaje: ");
            int pesaje = leeIntNoNegativo();
            System.out.print("Rut cosechador: ");
            Rut rut = verificadorRut();
            System.out.print("Id plan");
            int idPlan = leeIntNoNegativo();
            System.out.print("Id cuadrilla: ");
            int idCuadrilla = leeIntNoNegativo();
            System.out.print("Cantidad de Kilos: ");
            float cantidadKilos = leeFloatNoNegativo();
            System.out.print("Calidad: [1=Excelente, 2=Suficiente, 3=Deficiente] ");
            int opcion = leeIntNoNegativo();
            Calidad calidad;
            switch (opcion) {
                case 1:calidad = Calidad.EXCELENTE;break;
                case 2:calidad = Calidad.SUFICIENTE;break;
                case 3:calidad = Calidad.DEFICIENTE;break;
                default:
                    System.out.println("Opcion invalidado");
                    return;
            }

            ControlProduccion.addPesaje(pesaje,rut,idPlan,idCuadrilla,cantidadKilos,calidad);
            System.out.println("\nPesaje agregado exitosamente al cosechador");
        } catch (InputMismatchException e) {
            System.out.println("Error: En una o mas datos de entrada");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }
    }

    private void pagaPesajesPendientesACosechador() {
        try{
            System.out.println("Pagando pesajes pendientes a un cosechador...");
            System.out.print("Id pago pesaje: ");
            int pagoPesaje = leeIntNoNegativo();
            System.out.print("Rut cosechador: ");
            Rut rut =  verificadorRut();

            //mensaje mas detallado
            double montoPagado = ControlProduccion.addPagoPesaje(pagoPesaje,rut);
            if(montoPagado>0){
                System.out.println("\nMonto pagado al cosechador: $"+montoPagado);
            }else{
                System.out.println("\nEl cosechador no posee pesajes impagos");
            }



        }catch (InputMismatchException e){
            System.out.println("Error: En una o mas datos de entrada");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }
    }

    private void listaPropietarios() {
        String[] propietarios = ControlProduccion.listPropietarios();
        if(propietarios.length == 0){
            System.out.println("Error: No se encontro propietarios registrados");
        }else {

            System.out.println("LISTADO DE PROPIETARIOS");
            System.out.println("---------------------------------------------------------------");
            System.out.printf("%-15s %-25s %-20s %-28s %-25s %-5s%n",
                    "Rut", "Nombre", "Dirección", "email", "Dirección comercial", "Nro. huertos");
            for (String pr : propietarios) {
                String[] datosP = pr.split(";");
                if (datosP[5] == null || datosP.length < 5) {
                    datosP[5] = "0";
                }
                System.out.printf("%-15s %-25s %-20s %-28s %-25s %-5s%n",
                        datosP[0], datosP[1], datosP[2], datosP[3], datosP[4], datosP[5]);
            }
        }
    }

    private void listaSupervisadores() {
        String[] supervisores = ControlProduccion.listSupervisores();
        if(supervisores.length == 0){
            System.out.println("Error: No se encontro supervisores registrados");

        }else {
            System.out.println("LISTADO DE SUPERVISORES");
            System.out.println("---------------------------------------------------------------");
            System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                    "Rut", "Nombre", "Dirección", "email", "Profesión", "Nombre cuadrilla");
            for (String s : supervisores) {
                String[] datosS = s.split(";");
                if (datosS[5] == null || datosS.length < 5) {
                    datosS[5] = "S/A";
                }
                System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                        datosS[0], datosS[1], datosS[2], datosS[3], datosS[4], datosS[5]);
            }
        }
    }

    private void listaCosechadores() {
        String[] cosechadores = ControlProduccion.listCosechadores();
        if(cosechadores.length == 0){
            System.out.println("Error: No se encontro cosechadores registrados");
        }else {
            System.out.println("LISTADO DE COSECHADORES");
            System.out.println("---------------------------------------------------------------");
            System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                    "Rut", "Nombre", "Dirección", "email", "Fecha nacimiento", "Nro. cuadrillas");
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
                System.out.printf("%-5s %-10s %-15s %-12s %-15s%n", cPartes[0], cPartes[1], cPartes[2], (Float.valueOf(cPartes[3])*100)+"%", cPartes[4]);
            }

        }
    }

    private void listaHuertos() {
        String[] listaHuertos = ControlProduccion.listHuertos();
        if (listaHuertos.length == 0) {
            System.out.println("No se encontraron huertos registrados");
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

            System.out.printf(
                    "%-6s %-18s %-14s %-14s %-10s %-15s %-15s %-12s %-20s %-18s %-8s%n",
                    "Id", "Nombre", "Fecha inicio", "Fecha término", "Meta kg", "Precio base Kg",
                    "Estado", "Id cuartel", "Nombre huerto", "Nro. cuadrillas", "Meta %");

            for (String p : listaPlanes) {
                String[] partes = p.split(";");
                System.out.printf("%-6s %-18s %-14s %-14s %-10s %-15s %-15s %-12s %-20s %-18s %-8s%n",
                        partes[0], partes[1], partes[2], partes[3], partes[4], partes[5],
                        partes[6], partes[7], partes[8], partes[9], partes[10] + "%");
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
        try {
            System.out.println("Ingrese el rut del cosechador");
            String rut = sc.next();
            Rut rutR = Rut.of(rut);
            String[] listaPesajes = ControlProduccion.listPesajesCosechador(rutR);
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

        } catch (NullPointerException e){
            System.out.println("Lista con null");
        } catch (GestionHuertosException e){
            System.out.println("Error: "+e.getMessage());
        }

    }

    private void listaPagosPesajes() {
        String[] listaPesajes = ControlProduccion.listPagosPesajes();
        if (listaPesajes.length == 0) {
            System.out.println("No se encontraron pesajes  pagados registrados");
        }else {
            System.out.println("LISTADO DE PAGOS PESAJES");
            System.out.println("-----------------------------");
            System.out.printf("%-5s %-12s %-10s %-10s %-18s%n", "Id", "Fecha", "Monto $", "Nro.Pesajes", "Rut Cosechador");
            for (String p : listaPesajes) {
                String[] pPartes = p.split(";");
                System.out.printf("%-5s %-12s %-10s %-10s %-18s%n", pPartes[0], pPartes[1], pPartes[2], pPartes[3], pPartes[4]);
            }
        }
    }


    //METODOS PRIVADOS DE VALIDACION DE DATOS
    private String leeStringNoVacio() {
        String strNoVacio;
        strNoVacio = sc.next();
        while (strNoVacio.isBlank()) {
            System.out.print("String debe ser no vacío. Intente nuevamente: ");
            strNoVacio = sc.next();
        }
        return strNoVacio;
    }

    private int leeIntNoNegativo() {
        String nroNoNegativoStr;
        int nroNoNegativo;
        nroNoNegativoStr = sc.next();

        while (true) {
            try {
                if (nroNoNegativoStr.isBlank()) {
                    System.out.print("Dato debe ser no vacío. Intente nuevamente: ");
                    nroNoNegativoStr = sc.next();
                }

                nroNoNegativo = Integer.parseInt(nroNoNegativoStr);

                if (nroNoNegativo >= 0) {
                    return nroNoNegativo;
                }

                System.out.print("Número debe ser no negativo. Intente nuevamente: ");
                nroNoNegativoStr = sc.next();

            } catch (NumberFormatException e) {
                System.out.print("Dato contiene carácter no válido. Intente nuevamente: ");
                nroNoNegativoStr = sc.next();
            }
        }
    }

    private float leeFloatNoNegativo() {
        String nroNoNegativoStr;
        float nroNoNegativo;
        nroNoNegativoStr = sc.next();
        while (true) {
            try {
                if (nroNoNegativoStr.isBlank()) {
                    System.out.print("Dato debe ser no vacío. Intente nuevamente: ");
                    nroNoNegativoStr = sc.next();
                }
                nroNoNegativo = Float.parseFloat(nroNoNegativoStr);
                if (nroNoNegativo >= 0) {
                    return nroNoNegativo;
                }
                System.out.print("Número debe ser no negativo. Intente nuevamente: ");
                nroNoNegativoStr = sc.next();
            } catch (NumberFormatException e) {
                System.out.print("Dato contiene carácter no válido. Intente nuevamente: ");
                nroNoNegativoStr = sc.next();
            }
        }
    }

    private double leeDoubleNoNegativo() {
        String nroNoNegativoStr;
        double nroNoNegativo;
        nroNoNegativoStr = sc.next();
        while (true) {
            try {
                if (nroNoNegativoStr.isBlank()) {
                    System.out.print("Dato debe ser no vacío. Intente nuevamente: ");
                    nroNoNegativoStr = sc.next();
                }
                nroNoNegativo = Double.parseDouble(nroNoNegativoStr);
                if (nroNoNegativo >= 0) {
                    return nroNoNegativo;
                }
                System.out.print("Número debe ser no negativo. Intente nuevamente: ");
                nroNoNegativoStr = sc.next();
            } catch (NumberFormatException e) {
                System.out.print("Dato contiene carácter no válido. Intente nuevamente: ");
                nroNoNegativoStr = sc.next();
            }
        }
    }

    private LocalDate leeFechaValida() {
        String fechaString;
        LocalDate fecha;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            try {
                fechaString = leeStringNoVacio();

                fecha = LocalDate.parse(fechaString, formatter);
                return fecha;

            } catch (DateTimeParseException e) {
                System.out.print("Dato contiene formato no válido (use dd/MM/yyyy). Intente nuevamente: ");
            }
        }
    }

    private Rut verificadorRut() throws GestionHuertosException{


        while (true){

            String rutStr = leeStringNoVacio();
            if (rutStr.matches("^\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]$")) {
                String rutStrCopia = rutStr.replace(".","").replace("-","");
                String numero = rutStrCopia.substring(0, rutStrCopia.length()-1);
                char guion = rutStrCopia.charAt(rutStrCopia.length()-1);


                int suma = 0;
                int multiplicador = 2;
                for (int i = numero.length() - 1; i >= 0; i--) {
                    suma += Character.getNumericValue(numero.charAt(i)) * multiplicador;
                    multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
                }

                int resto = 11- (suma % 11);
                char dvCalculado;
                if (resto == 11) {
                    dvCalculado = '0';
                } else if (resto == 10) {
                    dvCalculado = 'K';
                } else {
                    dvCalculado = (char) (resto + '0');
                }
                System.out.println(dvCalculado);
                if (!(Character.toUpperCase(guion) == dvCalculado)) {
                    throw new GestionHuertosException("Guion de rut invalido");
                } else{
                    return Rut.of(rutStr);
                }

            } else{
                throw new GestionHuertosException("Formato de rut invalido");
            }





        }


    }
}

