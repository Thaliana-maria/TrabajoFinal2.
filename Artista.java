// Artista.java
public class Artista {
    private String nombre;
    private String pais;
    private String generoMusical;

    public Artista(String nombre, String pais, String generoMusical) {
        this.nombre = nombre;
        this.pais = pais;
        this.generoMusical = generoMusical;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    @Override
    public String toString() {
        return nombre + " (" + pais + ")";
    }
}