// GestorMusica.java
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class GestorMusica {
    private List<ListaReproduccion> listas;
    private List<Artista> artistas;
    private List<Cancion> canciones;

    public GestorMusica() {
        this.listas = new ArrayList<ListaReproduccion>();
        this.artistas = new ArrayList<Artista>();
        this.canciones = new ArrayList<Cancion>();
    }

    public List<ListaReproduccion> getListas() {
        return listas;
    }

    public List<Artista> getArtistas() {
        return artistas;
    }

    public List<Cancion> getCanciones() {
        return canciones;
    }

    public void agregarLista(ListaReproduccion lista) {
        listas.add(lista);
    }

    public void agregarArtista(Artista artista) {
        artistas.add(artista);
    }

    public void agregarCancion(Cancion cancion) {
        canciones.add(cancion);
    }

    public void cargarDatosIniciales() {
        File archivo = new File("datos_musica.txt");
        if (!archivo.exists()) {
            crearArchivoInicial();
        }
        leerArchivo();
    }

    private void crearArchivoInicial() {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter("datos_musica.txt"));
            writer.println("ARTISTA|The Beatles|Reino Unido|Rock");
            writer.println("ARTISTA|Shakira|Colombia|Pop Latino");
            writer.println("ARTISTA|Bad Bunny|Puerto Rico|Reggaeton");
            writer.println("CANCION|Hey Jude|431|Rock|The Beatles");
            writer.println("CANCION|Let It Be|243|Rock|The Beatles");
            writer.println("CANCION|Waka Waka|212|Pop Latino|Shakira");
            writer.println("CANCION|Titi Me Pregunto|256|Reggaeton|Bad Bunny");
            writer.println("LISTA|Mis Favoritas");
            writer.println("LISTA|Clasicos del Rock");
            writer.println("LISTA|Fiesta Latina");
        } catch (IOException e) {
            System.err.println("Error al crear archivo inicial: " + e.getMessage());
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }

    private void leerArchivo() {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("datos_musica.txt"));
            String linea;
            while ((linea = reader.readLine()) != null) {
                procesarLinea(linea);
            }
        } catch (IOException e) {
            System.err.println("Error al leer archivo: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar archivo: " + e.getMessage());
                }
            }
        }
    }

    private void procesarLinea(String linea) {
        String[] partes = linea.split("\\|");
        if (partes.length == 0) return;

        if (partes[0].equals("ARTISTA")) {
            if (partes.length == 4) {
                Artista artista = new Artista(partes[1], partes[2], partes[3]);
                agregarArtista(artista);
            }
        } else if (partes[0].equals("CANCION")) {
            if (partes.length == 5) {
                Artista artistaCancion = buscarArtistaPorNombre(partes[4]);
                if (artistaCancion != null) {
                    Cancion cancion = new Cancion(partes[1], Integer.parseInt(partes[2]), partes[3], artistaCancion);
                    agregarCancion(cancion);
                }
            }
        } else if (partes[0].equals("LISTA")) {
            if (partes.length == 2) {
                ListaReproduccion lista = new ListaReproduccion(partes[1]);
                agregarLista(lista);
            }
        }
    }

    private Artista buscarArtistaPorNombre(String nombre) {
        for (Artista a : artistas) {
            if (a.getNombre().equals(nombre)) {
                return a;
            }
        }
        return null;
    }

    public void guardarDatos() {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter("datos_musica.txt"));
            for (Artista a : artistas) {
                writer.println("ARTISTA|" + a.getNombre() + "|" + a.getPais() + "|" + a.getGeneroMusical());
            }
            for (Cancion c : canciones) {
                writer.println("CANCION|" + c.getTitulo() + "|" + c.getDuracion() + "|" + c.getGenero() + "|" + c.getArtista().getNombre());
            }
            for (ListaReproduccion l : listas) {
                writer.println("LISTA|" + l.getNombre());
            }
        } catch (IOException e) {
            System.err.println("Error al guardar datos: " + e.getMessage());
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }
}