public class Main {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(4);

        grafo.agregarArista(0, 1, 10);
        grafo.agregarArista(0, 2, 6);
        grafo.agregarArista(0, 3, 5);
        grafo.agregarArista(1, 3, 15);
        grafo.agregarArista(2, 3, 4);

        Kruskal kruskal = new Kruskal();
        kruskal.ejecutar(grafo);
    }
}