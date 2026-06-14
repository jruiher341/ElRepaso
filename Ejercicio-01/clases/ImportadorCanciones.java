package clases;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ImportadorCanciones {
    String file = "../canciones_crudas.txt";
    
    public ArrayList<Cancion> leerCanciones(String file) {
        ArrayList<Cancion> listaCanciones = new ArrayList<>();
        
        try {
            // Abre el archivo
            FileReader archivo = new FileReader(file);
            // Lee
            BufferedReader br = new BufferedReader(archivo);

            String linea;

            // Imprime cada linea
            while((linea = br.readLine())!=null) {
                // El array partes contendra cada elemento de la linea por separado (ademas de saltarse el elemento del split)
                String[] partes = linea.split(" - ");
                // Creamos el objeto "nuevo" que es de clase Cancion que tendra los parametros de los elementos que hemos obtenido del array filtrado
                Cancion nueva = new Cancion(partes[0], partes[1]);

                // Añadimos a la lista el nuevo objeto 
                listaCanciones.add(nueva);

                // Pasamos de linea
                linea = br.readLine();
            }
            // Cerramos el buffer una vez su trabajo se haya realizado (ya que es un almacenamiento temporal)
            br.close();

            // Gestion de errores
        } catch (FileNotFoundException fnfe) {
            System.out.println("ERROR, no se ha encontrado el archivo");
        } catch (IOException ioe) {
            System.out.println("ERROR, no se ha podifo leer el archivo");
        }
        

        return listaCanciones;
    }
}
