import java.util.Scanner;

public class RegistroGremioCompleto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Preguntar cuántos miembros
        System.out.print("¿Cuántos miembros tiene el gremio? ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        // Crear el array de personajes
        Personaje[] gremio = new Personaje[cantidad];

        // 2. Pedir datos de cada miembro
        System.out.println("=== REGISTRO DE MIEMBROS ===");
        for (int i = 0; i < gremio.length; i++) {
            // Crear cada miembro usando la utilidad centralizada
            gremio[i] = CreacionHeroe.crear(sc);
        }

        // 3. Mostrar tabla completa
        System.out.println("\n=== TABLA DEL GREMIO ===");
        System.out.println("Nombre | Clase | Nivel | Vida | Ataque | Defensa | Oro");
        for (int i = 0; i < gremio.length; i++) {
            System.out.println(gremio[i].nombre + " | " + gremio[i].clase + " | " + gremio[i].nivel
                    + " | " + gremio[i].vida + " | " + gremio[i].ataque + " | " + gremio[i].defensa + " | " + gremio[i].oro);
        }

        // 4. Calcular estadísticas
        if (gremio.length == 0) {
            System.out.println("El gremio está vacío.");
            sc.close();
            return;
        }

        double oroTotal = 0;
        int sumaVida = 0;
        int sumaLevel = 0;
        int posMaxVida = 0;
        int posMinVida = 0;

        for (int i = 0; i < gremio.length; i++) {
            oroTotal += gremio[i].oro;
            sumaVida += gremio[i].vida;
            sumaLevel += gremio[i].nivel;

            if (gremio[i].vida > gremio[posMaxVida].vida) {
                posMaxVida = i;
            }
            if (gremio[i].vida < gremio[posMinVida].vida) {
                posMinVida = i;
            }
        }

        double oroPromedio = oroTotal / gremio.length;
        double vidaPromedio = (double) sumaVida / gremio.length;
        double nivelPromedio = (double) sumaLevel / gremio.length;

        // Contar miembros sobre el promedio de nivel
        int sobreNivel = 0;
        for (int i = 0; i < gremio.length; i++) {
            if (gremio[i].nivel > nivelPromedio) {
                sobreNivel++;
            }
        }

        System.out.println("\n=== ESTADÍSTICAS ===");
        System.out.println("Oro total: " + oroTotal);
        System.out.println("Oro promedio: " + oroPromedio);
        System.out.println("Vida promedio: " + vidaPromedio);
        System.out.println("Nivel promedio: " + nivelPromedio);
        System.out.println("Miembro con más vida: " + gremio[posMaxVida].nombre + " (" + gremio[posMaxVida].vida + ")");
        System.out.println("Miembro con menos vida: " + gremio[posMinVida].nombre + " (" + gremio[posMinVida].vida + ")");
        System.out.println("Miembros sobre el nivel promedio: " + sobreNivel);

        // 5. Buscar por nombre
        System.out.print("\n¿A quién buscas? ");
        String buscado = sc.nextLine();
        int posBuscado = -1;

        for (int i = 0; i < gremio.length; i++) {
            if (gremio[i].nombre.equalsIgnoreCase(buscado)) {
                posBuscado = i;
                break;
            }
        }

        if (posBuscado != -1) {
            System.out.println("\n=== FICHA DE " + gremio[posBuscado].nombre.toUpperCase() + " ===");
            System.out.println("Clase: " + gremio[posBuscado].clase);
            System.out.println("Nivel: " + gremio[posBuscado].nivel);
            System.out.println("Vida: " + gremio[posBuscado].vida + "/" + gremio[posBuscado].vidaMaxima);
            System.out.println("Ataque: " + gremio[posBuscado].ataque);
            System.out.println("Defensa: " + gremio[posBuscado].defensa);
            System.out.println("Oro: " + gremio[posBuscado].oro);
        } else {
            System.out.println(buscado + " no pertenece al gremio.");
        }

        // 6. Aplicar subsidio a miembros nivel < 5
        System.out.println("\n=== EVENTO: SUBSIDIO DEL GREMIO ===");
        int subsidiados = 0;
        for (int i = 0; i < gremio.length; i++) {
            if (gremio[i].nivel < 5) {
                gremio[i].oro += 50;
                subsidiados++;
                System.out.println(gremio[i].nombre + " recibió 50 de oro.");
            }
        }
        System.out.println("Total subsidiados: " + subsidiados);

        sc.close();
    }
}

