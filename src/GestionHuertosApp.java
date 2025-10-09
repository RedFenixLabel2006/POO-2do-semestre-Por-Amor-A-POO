import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;


public class GestionHuertosApp {

    private ArrayList<ControlProduccion> controles = new ArrayList<>() ;
    private Scanner sc = new Scanner(System.in);


    private void creaPersona(){
        System.out.println("Creando una persona . . .");
        System.out.println("Rol persona (1=Propietario, 2=Supervisor, 3=Cosechador): ");
        int  opcion = sc.nextInt();
        System.out.println("Rut: ");
        String rut = sc.next();
        System.out.println("Nombre: ");
        String nombre = sc.next();
        System.out.println("Email: ");
        String email = sc.next();
        System.out.println("Direccion: ");
        String direccion = sc.next();

        switch (opcion){
            case 1:
                System.out.println("Direccion Comercial : ");
                 String direcCome = sc.next();
                if(ControlProduccion.PorcreatePropietario(rut, nombre, email, direccion, direcCome)){
                    System.out.println("Propietario creado exitosamente");
                }
                break;
            case 2:
                System.out.println("Profesion: ");
                String prof = sc.next();
                if(ControlProduccion.createSupervisor(rut, nombre, email, direccion, prof)){
                    System.out.println("Supervisor creado exitosamente");
                }
                break;
            case 3:
                System.out.println("Fecha nacimiento (dd/MM/yyyy): )");
                sc.useDelimiter("/");
                int dia = sc.nextInt();
                int mes = sc.nextInt();
                int anio = sc.nextInt();
                LocalDate nacimiento = LocalDate.of(anio, mes, dia);
                if(ControlProduccion.creaCosechador(rut, nombre, email, direccion, nacimiento)){
                    System.out.println("Cosechador creado exitosamente");
                }
        }
    }
    private void creaCultivo(){
        System.out.println("Creando una Cultivo . . .");
        System.out.println("Identificacion: ");
        int  identificacion = sc.nextInt();
        System.out.println("Especie: ");
        String especie = sc.next();
        System.out.println("Variedad: ");
        String variedad = sc.next();
        System.out.println("Rendimiento: ");
        float rendimiento = sc.nextFloat();

        if(ControlProduccion.createCultivo(identificacion, especie,variedad, rendimiento)){
            System.out.println("Cultivo creado exitosamente");
        }
    }

    private void creaPlanDeCosecha(){
        System.out.println("Creando un plan de cosecha . . .");
        System.out.println("Id del plan: ");
        int idPlan = sc.nextInt();
        System.out.println("Nombre del plan: ");
        String nombrePlan = sc.nextLine();
        sc.next();
        System.out.println("Fecha de inicio (dd/MM/yyyy): ");
        sc.useDelimiter("/");
        int dia = sc.nextInt();
        int mes = sc.nextInt();
        int anio = sc.nextInt();
        LocalDate fechaInicio = LocalDate.of(anio, mes, dia);
        System.out.println("Fecha de termino (dd/MM/yyyy): ");
        dia = sc.nextInt();
        mes = sc.nextInt();
        anio = sc.nextInt();
        LocalDate fechaTermino = LocalDate.of(anio, mes, dia);
        System.out.println("Meta (Kilos): ");
        double metaKilos = sc.nextDouble();
        System.out.println("Precio base por kilo: ");
        double precioBasePorKilo = sc.nextDouble();
        System.out.println("Nombre huerto");
        String nombreHuerto = sc.next();
        System.out.println("Id cuartel");
        int cuartel = sc.nextInt();

        if(ControlProduccion.createPlanCosecha(idPlan,nombrePlan, fechaInicio, fechaTermino, metaKilos, precioBasePorKilo, nombreHuerto,cuartel)){
            System.out.println("Plan de cosecha creado exitosamente");
            System.out.println("Nro. de cuadrillas: ");
            int cuadrillas  = sc.nextInt();
            for(int i = 0; i < cuadrillas; i++){
                System.out.println("Id cuadrilla: ");
                int idCuadrilla = sc.nextInt();
                System.out.println("Nombre cuadrilla: ");
                String nombreCuadrilla = sc.next();
                System.out.println("Rut supervisor: ");
                Rut rut = new Rut(sc.next());
                if(ControlProduccion.addCuadrillaPlan(idPlan, idCuadrilla, nombreCuadrilla, rut)){
                    System.out.println("Cuadrilla agregada exitosamente al plan de cosecha");
                }
            }

        }

    }
    public void asignaCosechadoresAPlan(){
        System.out.println("Creando un plan de cosecha . . .");
        System.out.println("Id del plan: ");
        int idPlan = sc.nextInt();
        System.out.println("Id cuadrilla:  ");
        String idCuadrilla = sc.next();
        System.out.println("Nro. cosechador a asignar: ");
        int nroCosecha = sc.nextInt();
        for(int i = 0; i < nroCosecha; i++){
            System.out.println("Fecha de inicio asignacion (dd/mm/yyyy): ");
            sc.useDelimiter("/");
            LocalDate fechaInicioAsignacion = LocalDate.parse(sc.next());
            System.out.println("Fecha de termino asignacion (dd/mm/yyyy): ");
            LocalDate fechaTerminoAsignacion = LocalDate.parse(sc.next());
            System.out.println("Meta (Kilos): ");
            Double metaKilos = sc.nextDouble();
            System.out.println("Rut cosechador: ");
            Rut rut = new Rut(sc.next());
            if(ControlProduccion.adCosechadorToCuadrilla(idPlan, idCuadrilla, fechaInicioAsignacion,fechaTerminoAsignacion,metaKilos,rut)) {
                System.out.println("Cosechador asignado exitosamente a una cuadrilla del plan de cosecha");
            }
        }
    }
    public void listaPersonas(){

        System.out.println("LISTADO DE PROPIETARIOS");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-15s %-25s %-20s %-28s %-25s %-5s%n",
                "Rut", "Nombre", "Dirección", "email", "Dirección comercial", "Nro. huertos");
        String[] propietarios = ControlProduccion.listPropietarios();
        for (String p : propietarios) {
            String[] datos = p.split(";");
            if (datos[4] == null) {
                datos[4] = "S/A";
            }
            if (datos[5] == null) {
                datos[5] = "0";
            }
            System.out.printf("%-15s %-25s %-20s %-28s %-25s %-5s%n",
                    datos[0], datos[1], datos[2], datos[3], datos[4], datos[5]);
        }
        System.out.println();

        System.out.println("LISTADO DE SUPERVISORES");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                "Rut", "Nombre", "Dirección", "email", "Profesión", "Nombre cuadrilla");
        String[] supervisores = ControlProduccion.listPersonas();
        for (String s : supervisores) {
            String[] datos = s.split(";");
            if (datos[4] == null) {
                datos[4] = "S/A";
            }
            if (datos[5] == null) {
                datos[5] = "S/A";
            }
            System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                    datos[0], datos[1], datos[2], datos[3], datos[4], datos[5]);
        }

        System.out.println();

        System.out.println("LISTADO DE COSECHADORES");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                "Rut", "Nombre", "Dirección", "email", "Fecha nacimiento", "Nro. cuadrillas");
        String[] cosechadores = ControlProduccion.listCosechadores();
        for (String c : cosechadores) {
            String[] datos = c.split(";");
            if (datos[4] == null) {
                datos[4] = "S/A";
            }
            if (datos[5] == null) {
                datos[5] = "0";
            }
            System.out.printf("%-15s %-25s %-20s %-28s %-15s %-15s%n",
                    datos[0], datos[1], datos[2], datos[3], datos[4], datos[5]);
        }


    }
}
