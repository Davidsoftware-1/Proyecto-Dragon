import java.util.Scanner;

public class TiendaHerrero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuánto oro tienes? ");
        double oro = sc.nextDouble();

        System.out.print("¿Cuánto ataque tienes? ");
        int ataque = sc.nextInt();

        System.out.print("¿Cuánta defensa tienes? ");
        int defensa = sc.nextInt();

        System.out.print("¿Cuál es tu vida máxima? ");
        int vidaMaxima = sc.nextInt();

        System.out.println("\n=== TIENDA DEL HERRERO ===");
        System.out.println("1. Espada de hierro (40 oro) +5 ataque");
        System.out.println("2. Hacha doble (85 oro) +10 ataque");
        System.out.println("3. Escudo reforzado (60 oro) +6 defensa");
        System.out.println("4. Armadura de placas (120 oro) +20 vida maxima");
        System.out.println("5. Salir");

        System.out.print("Elige opcion: ");
        int opcion = sc.nextInt();

        int precio = 0;
        int bonusAtaque = 0;
        int bonusDefensa = 0;
        int bonusVidaMaxima = 0;
        String nombre = "";

        switch (opcion) {
            case 1:
                precio = 40;
                bonusAtaque = 5;
                nombre = "Espada de hierro";
                break;
            case 2:
                precio = 85;
                bonusAtaque = 10;
                nombre = "Hacha doble";
                break;
            case 3:
                precio = 60;
                bonusDefensa = 6;
                nombre = "Escudo reforzado";
                break;
            case 4:
                precio = 120;
                bonusVidaMaxima = 20;
                nombre = "Armadura de placas";
                break;
            case 5:
                System.out.println("Saliste de la tienda del herrero.");
                sc.close();
                return;
            default:
                System.out.println("Opcion no valida.");
                sc.close();
                return;
        }

        if (oro < precio) {
            System.out.println("Oro insuficiente. Te faltan " + (precio - oro) + " monedas.");
            sc.close();
            return;
        }

        oro -= precio;
        ataque += bonusAtaque;
        defensa += bonusDefensa;
        vidaMaxima += bonusVidaMaxima;

        System.out.println("\nCompra exitosa: " + nombre);
        System.out.println("Oro restante: " + oro);
        System.out.println("Ataque actual: " + ataque);
        System.out.println("Defensa actual: " + defensa);
        System.out.println("Vida maxima actual: " + vidaMaxima);

        sc.close();
    }
}

