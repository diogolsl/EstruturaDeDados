public class Principal {
    public static void main(String[] args) {
        Grafo objGrafo = new Grafo(1000);

        objGrafo.construir(true);

        objGrafo.ordenarTopologico();
    }
}
