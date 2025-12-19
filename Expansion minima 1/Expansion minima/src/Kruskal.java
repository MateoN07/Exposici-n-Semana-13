import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kruskal {

    // Buscar el representante del nodo
    private int buscar(List<Integer> padre, int i) {
        if (padre.get(i) != i) {
            padre.set(i, buscar(padre, padre.get(i)));
        }
        return padre.get(i);
    }

    // Unir dos conjuntos
    private void unir(List<Integer> padre, int x, int y) {
        int raizX = buscar(padre, x);
        int raizY = buscar(padre, y);
        padre.set(raizX, raizY);
    }

    public void ejecutar(Grafo grafo) {
        Collections.sort(grafo.aristas);

        List<Integer> padre = new ArrayList<>();
        for (int i = 0; i < grafo.vertices; i++) {
            padre.add(i);
        }

        System.out.println("Árbol de Expansión Mínima:");

        for (Arista arista : grafo.aristas) {
            int x = buscar(padre, arista.origen);
            int y = buscar(padre, arista.destino);

            if (x != y) {
                System.out.println(
                        arista.origen + " -- " + arista.destino + " = " + arista.peso
                );
                unir(padre, x, y);
            }
        }
    }
}
