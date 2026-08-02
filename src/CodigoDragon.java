import java.util.Scanner;

public class CodigoDragon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Personaje[] escuadron = null;
        int cantidadEscuadron = 0;
        int opcion = 0;

        do {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║       ⚔  CÓDIGO DRAGÓN v1.0  ⚔        ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. Crear el escuadrón                  ║");
            System.out.println("║ 2. Ver el escuadrón                    ║");
            System.out.println("║ 3. Combate                             ║");
            System.out.println("║ 4. Tienda del herrero                  ║");
            System.out.println("║ 5. Estadísticas del gremio             ║");
            System.out.println("║ 6. Buscar héroe por nombre             ║");
            System.out.println("║ 7. Salir                               ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Elige opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:  // Crear escuadrón
                    System.out.print("¿Cuántos héroes tendrá tu escuadrón? ");
                    cantidadEscuadron = sc.nextInt();
                    sc.nextLine();
                    escuadron = new Personaje[cantidadEscuadron];

                    for (int i = 0; i < escuadron.length; i++) {
                        // Usar la utilidad centralizada para crear personajes
                        escuadron[i] = CreacionHeroe.crear(sc);
                    }

                    System.out.println("\n✓ Escuadrón creado con éxito.");
                    break;

                case 2:  // Ver escuadrón
                    if (escuadron == null || escuadron.length == 0) {
                        System.out.println("✗ Primero debes crear un escuadrón.");
                        break;
                    }

                    System.out.println("\n╔═══════════════════════════════════════════════════════════════════════╗");
                    System.out.println("║                       ⚔ TU ESCUADRÓN ⚔                              ║");
                    System.out.println("╠═══════════════════════════════════════════════════════════════════════╣");

                    for (int i = 0; i < escuadron.length; i++) {
                        String estado = escuadron[i].estaVivo ? "✓ VIVO" : "✗ DERROTADO";
                        System.out.printf("[%d] %-20s | %8s | Nv:%2d | Vida:%3d/%3d | Ataque:%2d | Defensa:%2d | %s%n",
                            i, escuadron[i].nombre, escuadron[i].clase, escuadron[i].nivel,
                            escuadron[i].vida, escuadron[i].vidaMaxima, escuadron[i].ataque,
                            escuadron[i].defensa, estado);
                    }
                    System.out.println("╚═══════════════════════════════════════════════════════════════════════╝");
                    break;

                case 3:  // Combate
                    if (escuadron == null || escuadron.length == 0) {
                        System.out.println("✗ Primero debes crear un escuadrón.");
                        break;
                    }

                    System.out.print("¿Quién pelea? (índice 0-" + (escuadron.length - 1) + "): ");
                    int indiceHeroe = sc.nextInt();

                    if (indiceHeroe < 0 || indiceHeroe >= escuadron.length) {
                        System.out.println("✗ Índice inválido.");
                        break;
                    }

                    Personaje combatiente = escuadron[indiceHeroe];

                    if (!combatiente.estaVivo) {
                        System.out.println("✗ " + combatiente.nombre + " está derrotado.");
                        break;
                    }

                    // Crear enemigo
                    System.out.println("\n⚔ ¡COMBATE EMPIEZA! ⚔");
                    int vidaDragon = 80;
                    int ataqueDragon = 15;
                    int turno = 1;

                    while (combatiente.vida > 0 && vidaDragon > 0) {
                        System.out.println("\n--- TURNO " + turno + " ---");

                        // El héroe ataca
                        int danio = combatiente.ataque - 5;
                        if (danio < 1) danio = 1;
                        vidaDragon -= danio;
                        System.out.println(combatiente.nombre + " ataca causando " + danio + " de daño. Dragón: " + vidaDragon);

                        if (vidaDragon <= 0) break;

                        // El dragón ataca
                        int danioRecibido = ataqueDragon - combatiente.defensa;
                        if (danioRecibido < 0) danioRecibido = 0;
                        combatiente.vida -= danioRecibido;
                        System.out.println("Dragón ataca causando " + danioRecibido + " de daño. " + combatiente.nombre + ": " + combatiente.vida);

                        turno++;
                    }

                    if (combatiente.vida > 0) {
                        System.out.println("\n🎉 ¡VICTORIA! " + combatiente.nombre + " venció al dragón.");
                        combatiente.oro += 100;
                    } else {
                        combatiente.vida = 0;
                        combatiente.estaVivo = false;
                        System.out.println("\n💀 DERROTA. " + combatiente.nombre + " fue derrotado.");
                    }
                    break;

                case 4:  // Tienda del herrero
                    if (escuadron == null || escuadron.length == 0) {
                        System.out.println("✗ Primero debes crear un escuadrón.");
                        break;
                    }

                    System.out.print("¿Quién compra? (índice 0-" + (escuadron.length - 1) + "): ");
                    int indiceComprador = sc.nextInt();

                    if (indiceComprador < 0 || indiceComprador >= escuadron.length) {
                        System.out.println("✗ Índice inválido.");
                        break;
                    }

                    Personaje comprador = escuadron[indiceComprador];
                    System.out.println("\n=== TIENDA DEL HERRERO ===");
                    System.out.println("Tu oro: " + comprador.oro);
                    System.out.println("1. Espada de hierro (40 oro) +5 ataque");
                    System.out.println("2. Hacha doble (85 oro) +10 ataque");
                    System.out.println("3. Escudo reforzado (60 oro) +6 defensa");
                    System.out.println("4. Armadura de placas (120 oro) +20 vida máxima");
                    System.out.println("5. Salir");

                    System.out.print("Elige: ");
                    int opcionTienda = sc.nextInt();

                    switch (opcionTienda) {
                        case 1:
                            if (comprador.oro >= 40) {
                                comprador.oro -= 40;
                                comprador.ataque += 5;
                                System.out.println("✓ Compraste Espada de hierro");
                            } else {
                                System.out.println("✗ Oro insuficiente.");
                            }
                            break;
                        case 2:
                            if (comprador.oro >= 85) {
                                comprador.oro -= 85;
                                comprador.ataque += 10;
                                System.out.println("✓ Compraste Hacha doble");
                            } else {
                                System.out.println("✗ Oro insuficiente.");
                            }
                            break;
                        case 3:
                            if (comprador.oro >= 60) {
                                comprador.oro -= 60;
                                comprador.defensa += 6;
                                System.out.println("✓ Compraste Escudo reforzado");
                            } else {
                                System.out.println("✗ Oro insuficiente.");
                            }
                            break;
                        case 4:
                            if (comprador.oro >= 120) {
                                comprador.oro -= 120;
                                comprador.vidaMaxima += 20;
                                comprador.vida += 20;
                                System.out.println("✓ Compraste Armadura de placas");
                            } else {
                                System.out.println("✗ Oro insuficiente.");
                            }
                            break;
                        case 5:
                            System.out.println("Sales de la tienda del herrero.");
                            break;
                        default:
                            System.out.println("✗ Opción de tienda inválida.");
                            break;
                    }
                    break;

                case 5:  // Estadísticas
                    if (escuadron == null || escuadron.length == 0) {
                        System.out.println("✗ Primero debes crear un escuadrón.");
                        break;
                    }

                    double oroTotal = 0;
                    double sumaVida = 0;
                    int posMax = 0;
                    int posMin = 0;
                    int vivosCount = 0;

                    for (int i = 0; i < escuadron.length; i++) {
                        oroTotal += escuadron[i].oro;
                        sumaVida += escuadron[i].vida;
                        if (escuadron[i].estaVivo) vivosCount++;

                        if (escuadron[i].ataque > escuadron[posMax].ataque) posMax = i;
                        if (escuadron[i].vida < escuadron[posMin].vida) posMin = i;
                    }

                    double promedioVida = sumaVida / escuadron.length;

                    System.out.println("\n╔════════════════════════════════════╗");
                    System.out.println("║    📊 ESTADÍSTICAS DEL GREMIO 📊    ║");
                    System.out.println("╠════════════════════════════════════╣");
                    System.out.printf("║ Oro total          : %.1f%n", oroTotal);
                    System.out.printf("║ Vida promedio      : %.1f%n", promedioVida);
                    System.out.println("║ El más fuerte      : " + escuadron[posMax].nombre);
                    System.out.println("║ El más débil       : " + escuadron[posMin].nombre);
                    System.out.println("║ Miembros vivos     : " + vivosCount + "/" + escuadron.length);
                    System.out.println("╚════════════════════════════════════╝");
                    break;

                case 6:  // Buscar héroe
                    if (escuadron == null || escuadron.length == 0) {
                        System.out.println("✗ Primero debes crear un escuadrón.");
                        break;
                    }

                    System.out.print("¿A quién buscas? ");
                    String buscado = sc.nextLine();
                    int posBuscado = -1;

                    for (int i = 0; i < escuadron.length; i++) {
                        if (escuadron[i].nombre.equalsIgnoreCase(buscado)) {
                            posBuscado = i;
                            break;
                        }
                    }

                    if (posBuscado != -1) {
                        Personaje encontrado = escuadron[posBuscado];
                        System.out.println("\n╔═════════════════════════════════════╗");
                        System.out.println("║  🎯 FICHA DE " + encontrado.nombre.toUpperCase());
                        System.out.println("╠═════════════════════════════════════╣");
                        System.out.println("║ Clase   : " + encontrado.clase);
                        System.out.println("║ Nivel   : " + encontrado.nivel);
                        System.out.println("║ Vida    : " + encontrado.vida + "/" + encontrado.vidaMaxima);
                        System.out.println("║ Ataque  : " + encontrado.ataque);
                        System.out.println("║ Defensa : " + encontrado.defensa);
                        System.out.println("║ Oro     : " + encontrado.oro);
                        System.out.println("╚═════════════════════════════════════╝");
                    } else {
                        System.out.println("✗ " + buscado + " no pertenece al gremio.");
                    }
                    break;

                case 7:  // Salir
                    System.out.println("\n╔════════════════════════════════════╗");
                    System.out.println("║  🎮 GRACIAS POR JUGAR 🎮            ║");
                    System.out.println("║  ⚔ CÓDIGO DRAGÓN v1.0 ⚔            ║");
                    System.out.println("╚════════════════════════════════════╝");

                    if (escuadron != null && escuadron.length > 0) {
                        double oroFinal = 0;
                        double vidaPromedio = 0;
                        int vivos = 0;

                        for (int i = 0; i < escuadron.length; i++) {
                            oroFinal += escuadron[i].oro;
                            vidaPromedio += escuadron[i].vida;
                            if (escuadron[i].estaVivo) vivos++;
                        }

                        vidaPromedio /= escuadron.length;

                        System.out.println("\n=== RESUMEN FINAL ===");
                        System.out.println("Miembros del gremio: " + escuadron.length);
                        System.out.println("Sobrevivientes: " + vivos);
                        System.out.printf("Oro total del gremio: %.1f%n", oroFinal);
                        System.out.printf("Vida promedio: %.1f%n", vidaPromedio);
                    }
                    break;

                default:
                    System.out.println("✗ Opción no válida.");
            }

        } while (opcion != 7);

        sc.close();
    }
}

