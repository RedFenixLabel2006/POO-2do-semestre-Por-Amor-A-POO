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
    }//COMPLETADO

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
    }//COMPLETADO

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
    }//COMPLETADO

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
    }//COMPLETADO

    private void creaPersona() {
       try{
           System.out.println("Creando una persona . . .");
           System.out.print("Rol persona (1=Propietario, 2=Supervisor, 3=Cosechador): ");
           int opcion = sc.nextInt();

               if (opcion < 1 || opcion > 3) {
                   System.out.println("Error: Rol inválido. Debe ser 1, 2 o 3.");
                   return;
               }
           System.out.print("Rut: ");
           Rut rut = Rut.of(sc.nextLine());
           System.out.print("Nombre: ");
           String nombre = sc.nextLine();
               if (nombre.isBlank()) {
                   System.out.println("Error: El nombre no puede estar vacío.");
                   return;
               }
           System.out.print("Email: ");
           String email = sc.nextLine();

               if (email.isBlank()) {
                   System.out.println("Error: El email no puede estar vacío.");
                   return;
               }
           System.out.print("Direccion: ");
           String direccion = sc.nextLine();
           if (direccion.isBlank()) {
               System.out.println("Error: La dirección no puede estar vacía.");
               return;
           }

           switch (opcion) {
                   case 1:
                       System.out.print("Direccion Comercial: ");
                       String direcCome = sc.nextLine();

                           if (direcCome.isBlank()) {
                               System.out.println("Error: La dirección comercial no puede estar vacía.");
                               return;
                           }
                       ControlProduccion.createPropietario(rut, nombre, email, direccion, direcCome);
                       System.out.println("\nPropietario creado exitosamente");
                       break;
                   case 2:
                       System.out.print("Profesion: ");
                       String prof = sc.nextLine();

                           if (prof.isBlank()) {
                               System.out.println("Error: La profesión no puede estar vacía.");
                               return;
                           }
                       ControlProduccion.createSupervisor(rut, nombre, email, direccion, prof);
                       System.out.println("\nSupervisor creado exitosamente");
                      break;
                   case 3:
                       System.out.print("Fecha nacimiento (dd/mm/aaaa): )");
                       DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                       LocalDate nacimiento = LocalDate.parse(sc.next(), formato);
                       ControlProduccion.createCosechador(rut, nombre, email, direccion, nacimiento);
                       System.out.println("\nCosechador creado exitosamente");
                       break;
               }
       }catch (InputMismatchException e){
           System.out.println("Error: Entrada inválida en uno o más datos de entrada");
       }catch( DateTimeParseException e){
           System.out.println("Error: Formato de la fecha no valido");
       }catch (GestionHuertosException e){
           System.out.println(e.getMessage());
       }

    }//COMPLETADO

    private void creaCultivo() {
        try{
            System.out.println("Creando un Cultivo . . .");
            System.out.print("Identificacion: ");
            int identificacion = sc.nextInt();
            if(identificacion < 0) {
                System.out.println("Error: La identificacion no puede ser negativa");
                return;
            }
            System.out.print("Especie: ");
            String especie = sc.nextLine();
            if(especie.isBlank()) {
                System.out.println("Error: La especie no ouede estar vacia");
                return;
            }
            System.out.print("Variedad: ");
            String variedad = sc.nextLine();
            if(variedad.isBlank()) {
                System.out.println("Error: La variedad no puede estar vacia");
                return;
            }
            System.out.print("Rendimiento: ");
            float rendimiento = sc.nextFloat();
            if(rendimiento < 0){
                System.out.println("Error: El rendimiento no puede ser negativo");
                return;
            }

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
           String nombre = sc.nextLine();
           if (nombre.isBlank()) {
               System.out.println("Error: El nombre no puede ser vacio");
               return;
           }
           System.out.print("Superficie: ");
           float superficie = sc.nextFloat();
           if(superficie < 0){
               System.out.println("Error: La superficie no puede ser negativo");
               return;
           }
           System.out.print("Ubicacion: ");
           String ubicacion = sc.nextLine();
           if(ubicacion.isBlank()){
               System.out.println("Error: La ubicacion no puede ser vacio");
               return;
           }
           System.out.print("Rut propietario: ");
           Rut rutPropietario = Rut.of(sc.nextLine());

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
          String nombre = sc.nextLine();
          if(nombre.isBlank()){
              System.out.println("Error: El nombre no  puede ser vacio");
              return;
          }
          System.out.print("Nro. de cuarteles: ");
          int nroCuarteles = sc.nextInt();
          if(nroCuarteles < 0){
              System.out.println("Error: El Nro. de cuarteles no puede ser negativo");
              return;
          }
          for (int i = 0; i < nroCuarteles; i++) {
              System.out.print("\nId cuartel: ");
              int idCuartel = sc.nextInt();
              if(idCuartel < 0){
                  System.out.println("Error: El id Cuartel no puede ser negativo");
                  return;
              }
              System.out.print("Superficie cuartel: ");
              float superficieCuartel = sc.nextFloat();
              if(superficieCuartel < 0){
                  System.out.println("Error: La superficie del cuartel no puede ser negativo");
                  return;
              }
              System.out.print("Id cultivo del cuartel: ");
              int idCultivo = sc.nextInt();
              if(idCultivo < 0){
                  System.out.println("Error: El id cultivo del cuartel no puede ser negativo");
                  return;
              }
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
    }//en proceso

    private void cambiaEstadoCuartel() {
        try{
            System.out.println("Cambiando estado de un cuartel...");
            System.out.print("Id cuartel: ");
            int idCuartel = sc.nextInt();
            if(idCuartel < 0){
                System.out.println("Error: El id Cuartel no puede ser negativo");
                return;
            }
            System.out.print("Nombre del huerto: ");
            String nombreHuerto = sc.nextLine();
            if(nombreHuerto.isBlank()){
                System.out.println("Error el nombre del Huerto no puede ser vacio");
                return;
            }
            System.out.println("Nuevo Estado de Cuartel: [1=Reposo invernal, 2=Floracion, 3=Cuaja, 4=Fructificacion, 5=Maduracion, 6=Cosecha, 7=Postcosecha] ");
            EstadoFenologico estado = EstadoFenologico.valueOf(sc.next().toUpperCase());

            ControlProduccion.changeEstadoCuartel(nombreHuerto, idCuartel, estado);
            System.out.println("Estado del cuartel cambiado exitosamente");
        }catch (InputMismatchException e){
            System.out.println("Error: En una o mas datos de entrada");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }

    }//en proceso

    private void creaPlanDeCosecha() {
        try{
            System.out.println("Creando un plan de cosecha . . .");
            System.out.print("Id del plan: ");
            int idPlan = sc.nextInt();
            if(idPlan < 0){
                System.out.println("Error: El id del plan no puede ser negativo");
                return;
            }
            System.out.print("Nombre del plan: ");
            String nombrePlan = sc.nextLine();
            sc.next();
            if(nombrePlan.isBlank()){
                System.out.println("Error: El nombre del plan no puede ser vacio");
                return;
            }
            System.out.print("Fecha de inicio (dd/mm/aaaa): ");
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaInicio = LocalDate.parse(sc.next(),formato);

            System.out.print("Fecha de termino (dd/mm/aaaa): ");
            LocalDate fechaTermino = LocalDate.parse(sc.next(),formato);

            System.out.print("Meta (Kilos): ");
            double metaKilos = sc.nextDouble();
            if(metaKilos < 0){
                System.out.println("La meta no puede ser negativa");
                return;
            }
            System.out.print("Precio base por kilo: ");
            float precioBasePorKilo = sc.nextFloat();
            if(precioBasePorKilo < 0){
                System.out.println("El precio no puede ser negativa");
            }
            System.out.print("Nombre huerto: ");
            String nombreHuerto = sc.nextLine();
            if(nombreHuerto.isBlank()){
                System.out.println("Error: El nombre huerto no puede ser vacio");
            }
            System.out.print("Id cuartel: ");
            int cuartel = sc.nextInt();
            if(cuartel < 0){
                System.out.println("Error: El id cuartel no puede ser negativa");
            }

            ControlProduccion.createPlanCosecha(idPlan, nombrePlan, fechaInicio, fechaTermino, metaKilos, precioBasePorKilo, nombreHuerto, cuartel);
            System.out.println("Plan de cosecha creado exitosamente");

        }catch (InputMismatchException e){
            System.out.println("Error: En una o mas datos de entrada");
        }catch (DateTimeParseException e){
            System.out.println("Error: En el formato de la fecha: ");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }
    }//en proceso

    private void cambiaEstadoPlan() {
        try{
            System.out.println("Cambiando el estado de un plan...");
            System.out.print("Id Plan: ");
            int idPlan = sc.nextInt();
            if(idPlan < 0){
                System.out.println("Error: El id del plan no puede ser negativo");
                return;
            }
            System.out.print("Nuevo Estado del plan: [1=Planificado, 2=Ejecutando, 3=Cerrado, 4=Cancelado] ");
            EstadoPlan estadoPlan = EstadoPlan.valueOf(sc.nextLine().toUpperCase());

            ControlProduccion.changeEstadoPlan(idPlan, estadoPlan);
            System.out.println("Estado del cuartel cambiado exitosamente");

        }catch (InputMismatchException e){
            System.out.println("Error: En una o mas datos de entrada");
        }catch(GestionHuertosException e){
            System.out.println(e.getMessage());
        }
    }//en proceso

    private void agregaCuadrillasAPlan() {
        try{
            System.out.println("Agregando un cuadrillas a un plan de cosecha...");
            System.out.print("Id del plan: ");
            int idPlan = sc.nextInt();
            if(idPlan < 0){
                System.out.println("Error: El id del plan no puede ser negativa");
                return;
            }
            System.out.print("Nro. de cuadrillas: ");
            int cuadrillas = sc.nextInt();
            if(cuadrillas < 0){
                System.out.println("Error: El Nro. de cuadrillas no puede ser negativa");
                return;
            }
            System.out.println();
            for (int i = 0; i < cuadrillas; i++) {
                System.out.println("Id cuadrilla: ");
                int idCuadrilla = sc.nextInt();
                if(idCuadrilla < 0){
                    System.out.println("Error: El idCuadrilla no puede ser negativa");
                    return;
                }
                System.out.println("Nombre cuadrilla: ");
                String nombreCuadrilla = sc.nextLine();
                if(nombreCuadrilla.isBlank()){
                    System.out.println("Error:  El nombre cuadrilla no puede ser vacio");
                    return;
                }
                System.out.println("Rut supervisor: ");
                Rut rut = Rut.of(sc.nextLine());

                ControlProduccion.addCuadrillaToPlan(idPlan, idCuadrilla, nombreCuadrilla, rut);
                System.out.println("Cuadrilla agregada exitosamente al plan de cosecha");
            }
        }catch (InputMismatchException e){
            System.out.println("Error: En una o mas datos de entrada");
        }catch (GestionHuertosException e){
            System.out.println(e.getMessage());
        }

    }//en proceso
    
    private void asignaCosechadoresAPlan() {
        try {
        System.out.println("Asignando cosechadores a un plan de cosecha...");
        System.out.print("Id del plan: ");
        int idPlan = sc.nextInt();
        System.out.print("Id cuadrilla:  ");
        int idCuadrilla = sc.nextInt();
        System.out.print("Nro. cosechador a asignar: ");
        int nroCosecha = sc.nextInt();
        System.out.println();
        for (int i = 0; i < nroCosecha; i++) {

                DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                System.out.println("Fecha de inicio asignacion (dd/mm/yyyy): ");
                LocalDate fechaInicioAsignacion = LocalDate.parse(sc.next(),formato);
                System.out.println("Fecha de termino asignacion (dd/mm/yyyy): ");
                LocalDate fechaTerminoAsignacion = LocalDate.parse(sc.next(),formato);
                System.out.println("Meta (Kilos): ");
                Double metaKilos = sc.nextDouble();
                if(metaKilos < 0){
                    System.out.println("La meta no puede ser negativa");
                    return;
                }
                System.out.println("Rut cosechador: ");
                Rut rut = Rut.of(sc.nextLine());
                ControlProduccion.addCosechadorToCuadrilla(idPlan, idCuadrilla, fechaInicioAsignacion, fechaTerminoAsignacion, metaKilos, rut);
                System.out.println("Cosechador asignado exitosamente a una cuadrilla del plan de cosecha");
        }
    }catch (InputMismatchException e){
        System.out.println("Error: En una o mas datos de entrada");
    }catch (DateTimeParseException e){
        System.out.println("Error: Fecha de asignacion (dd/mm/yyyy): ");
    }catch (GestionHuertosException e){
        System.out.println(e.getMessage());
    }
    }//en proceso

    private void agregaPesajeACosechador() {
        try{
            System.out.println("Agregando Pesaje a un cosechador...");
            System.out.print("Id pesaje: ");
            int pesaje = sc.nextInt();
            if(pesaje < 0){
                System.out.println("Error: El pesaje no puede ser negativa");
                return;
            }
            System.out.print("Rut cosechador: ");
            Rut rut = Rut.of(sc.nextLine());
            if(rut == null){
                System.out.println("Error: El rut no puede ser vacio");
                return;
            }
            System.out.print("Id plan");
            int idPlan = sc.nextInt();
            if(idPlan < 0){
                System.out.println("Error: El idPlan no puede ser negativa");
                return;
            }
            System.out.print("Id cuadrilla: ");
            int idCuadrilla = sc.nextInt();
            if(idCuadrilla < 0){
                System.out.println("Error: El idCuadrilla no puede ser negativa");
                return;
            }
            System.out.print("Cantidad de Kilos: ");
            float cantidadKilos = sc.nextFloat();
            if(cantidadKilos < 0){
                System.out.println("La cantidad de kilos no puede ser negativa");
                return;
            }
            System.out.print("Calidad: [1=Excelente, 2=Suficiente, 3=Deficiente] ");
            Calidad calidad = Calidad.valueOf(sc.next().toUpperCase());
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
            int pagoPesaje = sc.nextInt();
            if(pagoPesaje < 0){
                System.out.println("Error: El pesaje no puede ser negativa");
                return;
            }
            System.out.print("Rut cosechador: ");
            Rut rut = Rut.of(sc.next());
            if(rut == null){
                System.out.println("Error: El rut no puede ser vacio");
                return;
            }
            ControlProduccion.addPagoPesaje(pagoPesaje,rut);
            System.out.println("\nMonto pagado al cosechador: $"+ControlProduccion.addPagoPesaje(pagoPesaje,rut));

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
                    "utilidades.Rut", "Nombre", "Dirección", "email", "Dirección comercial", "Nro. huertos");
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
                    "utilidades.Rut", "Nombre", "Dirección", "email", "Profesión", "Nombre cuadrilla");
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
                    "utilidades.Rut", "Nombre", "Dirección", "email", "Fecha nacimiento", "Nro. cuadrillas");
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
    }//falta agregar meta%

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

    }

    private void listaPagosPesajes() {
        String[] listaPesajes = ControlProduccion.listPesajes();
        if (listaPesajes.length == 0) {
            System.out.println("No se encontraron pesajes registrados");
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



}

