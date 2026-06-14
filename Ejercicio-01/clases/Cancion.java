package clases;

public class Cancion {

    // Atributos
    private String titulo;
    private String artista;

    // Constructor
    public Cancion(String titulo, String artista){
        this.titulo = titulo;
        this.artista = artista;
    }

    // GETTERS
    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    // SETTERS
    public void setTitulo(String newTitulo) {
        this.titulo = newTitulo;
    }

    public void setArtista(String newArtista) {
        this.artista = newArtista;
    }



    @Override
    public String toString(){
        return titulo + " - " + artista;
    }
}
