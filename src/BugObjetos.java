public class BugObjetos {
    public static void main(String[] args) {

        Personaje p1 = new Personaje();
        p1.nombre = "Aria";
        p1.vida = 100;

        Personaje p2 = new Personaje();
        p2.nombre = "Kael";
        p2.vida = 150;

        Personaje p3 = new Personaje();
        p3.nombre = "Nyx";
        p3.vida = 90;

        System.out.println("p1: " + p1.nombre + " - " + p1.vida);
        System.out.println("p2: " + p2.nombre + " - " + p2.vida);
        System.out.println("p3: " + p3.nombre + " - " + p3.vida);
    }
}

