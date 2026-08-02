public class BugCiclo {
    public static void main(String[] args) {
        int i = 1;
        int suma = 0;

        while (i <= 10) {
            suma += i;
            i++;  // CORRECCIÓN: esta línea faltaba, causaba ciclo infinito
        }

        System.out.println("La suma es: " + suma);
    }
}

