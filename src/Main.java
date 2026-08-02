import java.lang.reflect.Method;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== MENU DE RETOS ===");
        System.out.println("1. Registro del gremio -> RegistroGremio");
        System.out.println("2. Registro del gremio completo -> RegistroGremioCompleto");
        System.out.println("3. Aventura -> Aventura");
        System.out.println("4. Bitácora de mazmorra -> BitacoraMazmorra");
        System.out.println("5. Análisis de temporada -> AnalisisTemporada");
        System.out.println("6. Tienda del herrero -> TiendaHerrero");
        System.out.println("7. Tienda de pociones -> TiendaPociones");
        System.out.println("8. Torneo del gremio -> TorneoGremio");
        System.out.println("9. Código dragón -> CodigoDragon");
        System.out.println("10. Retos de bug -> BugObjetos, BugEjercito, BugArray, BugCiclo, BugDecisiones, BugEstadisticas, BugScanner");
        System.out.println("11. Salir");
        System.out.print("Elige una opción: ");

        int opcion = sc.nextInt();

        String clase = switch (opcion) {
            case 1 -> "RegistroGremio";
            case 2 -> "RegistroGremioCompleto";
            case 3 -> "Aventura";
            case 4 -> "BitacoraMazmorra";
            case 5 -> "AnalisisTemporada";
            case 6 -> "TiendaHerrero";
            case 7 -> "TiendaPociones";
            case 8 -> "TorneoGremio";
            case 9 -> "CodigoDragon";
            case 10 -> null;
            default -> null;
        };

        if (opcion == 10) {
            System.out.println("\nRetos de bug disponibles en `src`.");
        } else if (clase != null) {
            ejecutarReto(clase);
        } else {
            System.out.println("Opción no válida.");
        }

        sc.close();
    }

    private static void ejecutarReto(String nombreClase) throws Exception {
        Method main = Class.forName(nombreClase).getMethod("main", String[].class);
        main.invoke(null, (Object) new String[0]);
    }
}
