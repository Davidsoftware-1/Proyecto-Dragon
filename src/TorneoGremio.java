import java.util.Scanner;

public class TorneoGremio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int vida = 100;
        double oro = 0;
        int peleasGanadas = 0;
        int opcion = 0;

        // do-while para el menú
        do {
            System.out.println("\n=== MENÚ DEL TORNEO ===");
            System.out.println("1. Pelear");
            System.out.println("2. Descansar");
            System.out.println("3. Ver estado");
            System.out.println("4. Retirarse");
            System.out.print("Elige: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:  // Pelear
                    vida -= 15;
                    oro += 40;
                    peleasGanadas++;
                    System.out.println("¡Ganaste un combate! Oro +40, Vida -15");
                    break;

                case 2:  // Descansar
                    if (oro >= 10) {
                        oro -= 10;
                        vida += 20;
                        if (vida > 100) vida = 100;
                        System.out.println("Descansaste. Vida +20, Oro -10");
                    } else {
                        System.out.println("No tienes oro suficiente para descansar.");
                    }
                    break;

                case 3:  // Ver estado
                    System.out.println("\n--- TU ESTADO ---");
                    System.out.println("Vida: " + vida);
                    System.out.println("Oro: " + oro);
                    System.out.println("Peleas ganadas: " + peleasGanadas);
                    System.out.println("----------------");
                    break;

                case 4:  // Retirarse
                    System.out.println("\nTe retiraste del torneo.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4 && vida > 0);  // Salir si elige 4 o si muere

        // Mostrar resumen final
        if (vida <= 0) {
            System.out.println("\n¡Has sido eliminado del torneo!");
        }

        System.out.println("\n=== RESUMEN FINAL ===");
        System.out.println("Peleas ganadas: " + peleasGanadas);
        System.out.println("Oro final: " + oro);
        System.out.println("Vida final: " + vida);

        sc.close();
    }
}

