import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Grafo {
    // Propriedades da classe
    private boolean[][] matriz = null;

    // metodo construtor da classe
    public Grafo(int tamanho) {
        matriz = new boolean[tamanho][tamanho];
    }

    // metodos da classe
    public void construir(boolean aleatorio) {
        boolean adjacencia = false;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                if (aleatorio) {
                    adjacencia = (((int) (10 * Math.random())) == 0);
                } else {
                    BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in));
                    try {
                        System.out.print("Digite <S> se " + j + " for pré-requisito de " + i + ": ");
                        adjacencia = leitor.readLine().equalsIgnoreCase("s");
                    } catch (Exception e) {}
                }
                matriz[i][j] = (adjacencia);
            }
        }
    }

    private void ordenarTopologicoRecursivo(boolean visitado[], int vertice) {
        visitado[vertice] = true;
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[vertice][i]) {
                if (!visitado[i]) {
                    ordenarTopologicoRecursivo(visitado, i);
                }
            }
        }
        System.out.print(vertice + ", ");
    }

    public void ordenarTopologico() {
        boolean[] visitado = new boolean[matriz.length];

        for  (int vertice = 0; vertice < matriz.length; vertice++) {
            if  (!visitado[vertice]) {
                ordenarTopologicoRecursivo(visitado, vertice);
            }
        }
        System.out.println();
    }
}
