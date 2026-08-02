import java.util.Scanner;

public class Aventura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Crear tres personajes
        // Personaje 1: datos fijos
        Personaje p1 = new Personaje();
        p1.nombre = "Aria la Veloz";
        p1.clase = "Arquero";
        p1.nivel = 8;
        p1.vida = 110;
        p1.vidaMaxima = 110;
        p1.ataque = 25;
        p1.defensa = 12;
        p1.oro = 300.0;
        p1.estaVivo = true;

        // Personaje 2: datos fijos
        Personaje p2 = new Personaje();
        p2.nombre = "Kael Forjador";
        p2.clase = "Guerrero";
        p2.nivel = 10;
        p2.vida = 150;
        p2.vidaMaxima = 150;
        p2.ataque = 30;
        p2.defensa = 20;
        p2.oro = 450.0;
        p2.estaVivo = true;

        // Personaje 3: pedido al jugador (usar utilidad centralizada)
        Personaje p3 = CreacionHeroe.crear(sc);

        // 2. Mostrar fichas
        System.out.println("\n=== FICHAS DE PERSONAJES ===");
        System.out.println("1. " + p1.nombre + " (" + p1.clase + ") | Nivel: " + p1.nivel + " | Vida: " + p1.vida + "/" + p1.vidaMaxima);
        System.out.println("2. " + p2.nombre + " (" + p2.clase + ") | Nivel: " + p2.nivel + " | Vida: " + p2.vida + "/" + p2.vidaMaxima);
        System.out.println("3. " + p3.nombre + " (" + p3.clase + ") | Nivel: " + p3.nivel + " | Vida: " + p3.vida + "/" + p3.vidaMaxima);

        // 3. Calcular poder y encontrar el más fuerte
        int poder1 = p1.ataque * 3 + p1.defensa * 2 + p1.nivel * 10;
        int poder2 = p2.ataque * 3 + p2.defensa * 2 + p2.nivel * 10;
        int poder3 = p3.ataque * 3 + p3.defensa * 2 + p3.nivel * 10;

        System.out.println("\n=== PODERES ===");
        System.out.println(p1.nombre + ": " + poder1);
        System.out.println(p2.nombre + ": " + poder2);
        System.out.println(p3.nombre + ": " + poder3);

        String masPoderoso = p1.nombre;
        if (poder2 > poder1 && poder2 > poder3) {
            masPoderoso = p2.nombre;
        } else if (poder3 > poder1 && poder3 > poder2) {
            masPoderoso = p3.nombre;
        }
        System.out.println("El más poderoso: " + masPoderoso);

        // 4. Simular ataque: p1 ataca a p3
        System.out.println("\n=== COMBATE ===");
        int danio = p1.ataque - p3.defensa;
        if (danio < 0) danio = 0;

        p3.vida -= danio;
        System.out.println(p1.nombre + " ataca a " + p3.nombre + " causando " + danio + " de daño");

        if (p3.vida <= 0) {
            p3.vida = 0;
            p3.estaVivo = false;
            System.out.println(p3.nombre + " ha caído en combate.");
        } else {
            System.out.println(p3.nombre + " sobrevive con " + p3.vida + " de vida.");
        }

        // 5. Mostrar estados (p1 y p2 no se vieron afectados)
        System.out.println("\n=== ESTADOS FINALES ===");
        System.out.println(p1.nombre + ": " + p1.vida + "/" + p1.vidaMaxima + " (intacto)");
        System.out.println(p2.nombre + ": " + p2.vida + "/" + p2.vidaMaxima + " (intacto)");
        System.out.println(p3.nombre + ": " + p3.vida + "/" + p3.vidaMaxima + " (dañado)");

        // 6. Curar p3
        System.out.println("\n=== CURACIÓN ===");
        p3.vida += 30;
        if (p3.vida > p3.vidaMaxima) {
            p3.vida = p3.vidaMaxima;
        }
        p3.estaVivo = true;
        System.out.println(p3.nombre + " fue curado. Vida actual: " + p3.vida + "/" + p3.vidaMaxima);

        sc.close();
    }
}

