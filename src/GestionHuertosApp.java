import java.util.Scanner;
import java.util.ArrayList;

public class GestionHuertosApp {
    private Scanner sc = new Scanner(System.in);
    //private ArrayList<ControlProduccion> control = new ArrayList<>();

    public static void main(String[] args) {




    }
    public void menu(){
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

        while (opcion>10 ||opcion < 1){
            System.out.println("Error: opcion fuera de rango: ");
            opcion = sc.nextInt();

        }

        switch (opcion){
            case 1: break;
            case 2: break;
            case 3: break;
            case 4: break;
            case 5: break;
            case 6: break;
            case 7: break;
            case 8: break;
            case 9: break;
            case 10: break;

        }

    }















}
