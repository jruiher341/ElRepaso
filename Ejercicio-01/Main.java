import java.util.ArrayList;

import clases.*;

public class Main {
    public static void main(String[] args) {
        ImportadorCanciones importador = new ImportadorCanciones();

        ArrayList<Cancion> misCanciones = importador.leerCanciones("canciones_crudas.txt");

        System.out.println("\n--MI PLAYLIST--\n");

        // Por cada Cancion(c) de mi lista de misCanciones, haz..
        for(Cancion c : misCanciones) {
            System.out.println(c);
        }
    }
}
