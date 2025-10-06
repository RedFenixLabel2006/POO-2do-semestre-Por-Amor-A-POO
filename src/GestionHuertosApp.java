import java.util.Scanner;
import java.util.ArrayList;

public class GestionHuertosApp {
    private Scanner sc = new Scanner(System.in);
    //private ArrayList<ControlProduccion> control = new ArrayList<>();
    ControlProduccion ControlProduccion = new ControlProduccion();

    public static void main(String[] args) {
        GestionHuertosApp gApp = new GestionHuertosApp();
        gApp.menu();
    }


    private void menu() {
        System.out.println(" *** Sistema de Gestion de Huertos ***");
        System.out.println("MENÚ DE OPCIONES");
        System.out.println("1. Crear Persona");
        System.out.println("2. Crear Cultivo");
        System.out.println("3. Crear Huerto");
        System.out.println("4. Crear Plan de Cosecha");
        System.out.println("5. Asignar Cosechadores a Plan");
        System.out.println("6. Listar Cultivos");
        System.out.println("7. Listar Huertos");
        System.out.println("8. Listar Personas");
        System.out.println("9. Listar Planes de Cosecha");
        System.out.println("10. Salir");
        System.out.println("   Opción:");
        int opcion = sc.nextInt();

        while (opcion > 10 || opcion < 1) {
            System.out.println("Error: opcion fuera de rango: ");
            opcion = sc.nextInt();

        }
        //en proceso...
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
                asignaCosechadores();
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
    }

    private void creaHuertos() {

        System.out.println("Creando un huerto ...");
        System.out.print("Nombre: ");
        String nombre = sc.next();
        System.out.print("Superficie: ");
        float superficie = sc.nextFloat();
        System.out.print("Ubicacion: ");
        int ubicacion = sc.nextInt();
        System.out.print("Rut propietario: ");
        String rutPropietario = sc.next();

        if (ControlProduccion.createHuerto(nombre, superficie, ubicacion, rutPropietario)){
            System.out.println("Huerto creado exitosamente \n");

            System.out.println("Agregando cuarteles al huerto");
            System.out.print("Nro. de cuarteles: ");
            int nroCuarteles = sc.nextInt();

            for(int i = 0; i < nroCuarteles; i++){
                System.out.print("Id cuartel: ");
                int idCuartel = sc.nextInt();
                System.out.print("Superficie cuartel: ");
                float superficieCuartel = sc.nextFloat();
                System.out.print("Id cultivo del cuartel: ");
                int  idCultivo = sc.nextInt();
                if(ControlProduccion.addCuartelToHuerto(nombre, idCuartel, superficieCuartel,idCultivo,)) {
                    System.out.print("Cuartel agregado exitosamente al huerto\n");
                }
            }

        }


    }

    private void listaCultivos() {
        String[] listaCultivos = ControlProduccion.listCultivos();
        if(listaCultivos.length == 0){
            System.out.println("No se encontraron cultivos registrados");
        }
        else{
            System.out.println("LISTADO DE CULTIVOS");
            System.out.println("-------------------");
            System.out.printf("%-5s %-10s %-15s %-12s %-15s%n",  "Id", "Especie", "Variedad", "Rendimiento", "Nro. cuarteles");

            for(String c : listaCultivos) {
                String[] cPartes = c.split(";");
                System.out.printf("%-5s %-10s %-15s %-12s %-15s%n", cPartes[0], cPartes[1], cPartes[2], cPartes[3], cPartes[4]);
            }

        }
    }
    private void listaHuertos() {
        String[] listaHuertos = ControlProduccion.listHuertos();
        if(listaHuertos.length == 0){
            System.out.println("No se encontraron cultivos registrados");
        }
        else{
            System.out.println("LISTADO DE HUERTOS");
            System.out.println("-------------------");
            System.out.printf("%-25s %-12s %-30s %-15s %-25s %-15s%n","Nombre", "Superficie", "Ubicación", "Rut propietario", "Nombre propietario", "Nro. cuarteles");
            for(String h : listaHuertos){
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



}//class


















}
