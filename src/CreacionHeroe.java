import java.util.Scanner;

public class CreacionHeroe {
    // Crea y devuelve un Personaje pidiendo los datos por consola.
    public static Personaje crear(Scanner sc) {
        Personaje p = new Personaje();

        System.out.println("\n=== CREACIÓN DE PERSONAJE ===");
        System.out.print("Nombre: ");
        p.nombre = sc.nextLine();

        System.out.print("Clase (Guerrero/Mago/Arquero): ");
        p.clase = sc.nextLine();

        System.out.print("Nivel: ");
        p.nivel = sc.nextInt();

        System.out.print("Vida: ");
        p.vida = sc.nextInt();
        p.vidaMaxima = p.vida;

        System.out.print("Ataque: ");
        p.ataque = sc.nextInt();

        System.out.print("Defensa: ");
        p.defensa = sc.nextInt();

        System.out.print("Oro: ");
        p.oro = sc.nextDouble();
        sc.nextLine(); // limpiar newline

        p.estaVivo = p.vida > 0;

        System.out.println("\n✓ Personaje creado: " + p.nombre + " (" + p.clase + ")\n");
        return p;
    }
}

