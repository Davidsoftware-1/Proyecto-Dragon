public class BugEstadisticas {
    public static void main(String[] args) {
        // CORRECCIÓN Bug 1: inicializar maximo con el primer elemento, no con 0
        int[] temperaturas = {-5, -12, -3, -7};

        int maximo = temperaturas[0];  // CORREGIDO: usar primer elemento
        int suma = 0;

        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] > maximo) {
                maximo = temperaturas[i];
            }
            suma += temperaturas[i];
        }

        // CORRECCIÓN Bug 2: hacer casting a double para preservar decimales
        double promedio = (double) suma / temperaturas.length;  // CORREGIDO: casting a double

        System.out.println("Máximo: " + maximo);
        System.out.println("Promedio: " + promedio);
    }
}

