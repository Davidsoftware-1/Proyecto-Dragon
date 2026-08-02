import java.util.Scanner;

public class BitacoraMazmorra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] oro = new int[7];

        // 1. Pedir el oro de cada sala
        System.out.println("=== EXPLORACIÓN DE LA MAZMORRA ===");
        for (int i = 0; i < oro.length; i++) {
            System.out.print("¿Cuánto oro encontraste en la sala " + (i + 1) + "? ");
            oro[i] = sc.nextInt();
        }

        // 2. Mostrar bitácora completa
        System.out.println("\n=== BITÁCORA ===");
        for (int i = 0; i < oro.length; i++) {
            System.out.println("Sala " + (i + 1) + ": " + oro[i] + " de oro");
        }

        // 3. Calcular oro total
        int total = 0;
        for (int i = 0; i < oro.length; i++) {
            total += oro[i];
        }
        System.out.println("\nOro total encontrado: " + total);

        // 4. Buscar una sala específica
        System.out.print("\n¿Cuánto oro había en la sala (1-7)? ");
        int sala = sc.nextInt();

        if (sala >= 1 && sala <= 7) {
            int indice = sala - 1;
            System.out.println("Sala " + sala + " tenía " + oro[indice] + " de oro.");
        } else {
            System.out.println("Número de sala inválido.");
        }

        // 5. Contar salas vacías
        int salasVacias = 0;
        for (int i = 0; i < oro.length; i++) {
            if (oro[i] == 0) {
                salasVacias++;
            }
        }
        System.out.println("Salas vacías: " + salasVacias);

        sc.close();
    }
}


