public class BugArray {
    public static void main(String[] args) {
        // CORRECCIÓN Bug 1: cambiar i <= vidas.length a i < vidas.length
        int[] vidas = {100, 85, 60, 40};

        for (int i = 0; i < vidas.length; i++) {  // CORREGIDO: < en vez de <=
            System.out.println("Personaje " + i + ": " + vidas[i]);
        }

        // CORRECCIÓN Bug 2: cambiar vidas.length() a vidas.length
        System.out.println("Total de héroes: " + vidas.length);  // CORREGIDO: sin paréntesis
    }
}

