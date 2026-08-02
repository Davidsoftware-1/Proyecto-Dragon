import java.util.Scanner;

public class RegistroGremio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== REGISTRO DEL GREMIO ===");

        // Pedir edad aparte, luego usar la utilidad de creación para el resto
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();

        Personaje p = CreacionHeroe.crear(sc);

        // Mantener el cálculo original de nivel derivado de vida para este reto
        int nivelDerivado = p.vida / 10;
        int poderCombate = p.ataque * 3 + p.defensa * 2;
        double oroRestante = p.oro - 50;

        // Mostrar ficha
        System.out.println("\n===== FICHA DEL AVENTURERO =====");
        System.out.println("Nombre    : " + p.nombre);
        System.out.println("Clase     : " + p.clase);
        System.out.println("Edad      : " + edad);
        System.out.println("Vida      : " + p.vida);
        System.out.println("Ataque    : " + p.ataque);
        System.out.println("Defensa   : " + p.defensa);
        System.out.println("Poder     : " + poderCombate);
        System.out.println("Nivel     : " + nivelDerivado);
        System.out.println("Oro (tras inscripción): " + oroRestante);
        System.out.println("================================");

        sc.close();
    }
}

