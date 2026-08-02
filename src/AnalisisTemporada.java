import java.util.Scanner;

public class AnalisisTemporada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] oroMensual = new int[12];

        // 1. Pedir los 12 valores
        System.out.println("=== REGISTRO DE ORO ANUAL ===");
        for (int i = 0; i < oroMensual.length; i++) {
            System.out.print("Oro del mes " + (i + 1) + ": ");
            oroMensual[i] = sc.nextInt();
        }

        // 2. Calcular total y promedio
        int total = 0;
        for (int i = 0; i < oroMensual.length; i++) {
            total += oroMensual[i];
        }
        double promedio = (double) total / oroMensual.length;

        // 3. Encontrar mejor y peor mes
        int maximo = oroMensual[0];
        int minimo = oroMensual[0];
        int posMejor = 0;
        int posPeor = 0;

        for (int i = 1; i < oroMensual.length; i++) {
            if (oroMensual[i] > maximo) {
                maximo = oroMensual[i];
                posMejor = i;
            }
            if (oroMensual[i] < minimo) {
                minimo = oroMensual[i];
                posPeor = i;
            }
        }

        // 4. Contar meses por encima del promedio
        int sobrePromedio = 0;
        for (int i = 0; i < oroMensual.length; i++) {
            if (oroMensual[i] > promedio) {
                sobrePromedio++;
            }
        }

        // 5. Buscar un valor específico
        System.out.print("\n¿Qué valor de oro buscas? ");
        int buscado = sc.nextInt();
        int posBuscado = -1;

        for (int i = 0; i < oroMensual.length; i++) {
            if (oroMensual[i] == buscado) {
                posBuscado = i;
                break;
            }
        }

        // 6. Calcular diferencia
        int diferencia = maximo - minimo;

        // Mostrar resultados
        System.out.println("\n=== ANÁLISIS ANUAL ===");
        System.out.println("Total anual: " + total);
        System.out.println("Promedio mensual: " + promedio);
        System.out.println("Mejor mes: mes " + (posMejor + 1) + " con " + maximo + " de oro");
        System.out.println("Peor mes: mes " + (posPeor + 1) + " con " + minimo + " de oro");
        System.out.println("Meses sobre el promedio: " + sobrePromedio);
        System.out.println("Diferencia máximo-mínimo: " + diferencia);

        if (posBuscado != -1) {
            System.out.println("Oro " + buscado + " encontrado en mes " + (posBuscado + 1));
        } else {
            System.out.println("Oro " + buscado + " no encontrado en ningún mes");
        }

        sc.close();
    }
}

