import java.util.Scanner;

public class TiendaPociones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuánto oro tienes? ");
        double oro = sc.nextDouble();

        System.out.print("¿Cuánta vida tienes actualmente? ");
        int vida = sc.nextInt();

        System.out.println("\n=== TIENDA DE POCIONES ===");
        System.out.println("1. Poción pequeña (20 oro) +30 vida");
        System.out.println("2. Poción grande (50 oro) +80 vida");
        System.out.println("3. Elixir de fuerza (120 oro) +10 ataque");
        System.out.println("4. Salir");

        System.out.print("Elige opción: ");
        int opcion = sc.nextInt();

        int precio = 0;
        int efecto = 0;
        String nombre = "";

        switch (opcion) {
            case 1:
                precio = 20;
                efecto = 30;
                nombre = "Poción pequeña";
                break;
            case 2:
                precio = 50;
                efecto = 80;
                nombre = "Poción grande";
                break;
            case 3:
                precio = 120;
                efecto = 10;
                nombre = "Elixir de fuerza";
                break;
            case 4:
                System.out.println("Saliste de la tienda.");
                sc.close();
                return;
            default:
                System.out.println("Opción no válida.");
                sc.close();
                return;
        }

        // Verificar oro
        if (oro < precio) {
            double falta = precio - oro;
            System.out.println("Oro insuficiente. Te faltan " + falta + " monedas.");
            sc.close();
            return;
        }

        // Realizar compra
        oro -= precio;
        vida += efecto;

        // Tope de vida en 150
        if (vida > 150) {
            System.out.println("¡Vida al máximo!");
            vida = 150;
        }

        System.out.println("\n✓ Compraste: " + nombre);
        System.out.println("Oro restante: " + oro);
        System.out.println("Vida actual: " + vida);

        sc.close();
    }
}

