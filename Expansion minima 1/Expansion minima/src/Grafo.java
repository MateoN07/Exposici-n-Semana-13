import java.util.ArrayList;
import java.util.List;

public class Grafo {
    int vertices;
    List<Arista> aristas;

    public Grafo(int vertices) {
        this.vertices = vertices;
        aristas = new ArrayList<>();
    }

    public void agregarArista(int origen, int destino, int peso) {
        aristas.add(new Arista(origen, destino, peso));
    }
}
