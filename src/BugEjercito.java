public class BugEjercito {
    public static void main(String[] args) {

        Personaje[] equipo = new Personaje[3];

        for (int i = 0; i < equipo.length; i++) {
            equipo[i] = new Personaje();
            equipo[i].nombre = "Personaje " + i;
            equipo[i].vida = 100;
        }

        for (int i = 0; i < equipo.length; i++) {
            System.out.println(equipo[i].nombre);
        }
    }
}

