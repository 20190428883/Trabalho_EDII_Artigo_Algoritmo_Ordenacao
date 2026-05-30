public class TimSort {
    private final int MIN_MERGE = 32;
    private int[] vetor;

    public TimSort(int[] array) {
        this.vetor = array;
    }

    private int minimo(int a, int b) {
        return (a <= b) ? a : b;
    }

    private void inserirSort(int esquerda, int direita) {
        for (int i = esquerda + 1; i <= direita; i++) {
            int valor = vetor[i];
            int j = i - 1;
            while (j >= esquerda && vetor[j] > valor) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = valor;
        }
    }

    private void merge(int esquerda, int meio, int direita) {
        int tamanhoEsquerda = meio - esquerda + 1;
        int tamanhoDireita = direita - meio;

        int[] arrayEsquerda = new int[tamanhoEsquerda];
        int[] arrayDireita = new int[tamanhoDireita];

        for (int i = 0; i < tamanhoEsquerda; i++) arrayEsquerda[i] = vetor[esquerda + i];
        for (int i = 0; i < tamanhoDireita; i++) arrayDireita[i] = vetor[meio + 1 + i];

        int i = 0, j = 0, k = esquerda;

        while (i < tamanhoEsquerda && j < tamanhoDireita) {
            if (arrayEsquerda[i] <= arrayDireita[j]) {
                vetor[k] = arrayEsquerda[i];
                i++;
            } else {
                vetor[k] = arrayDireita[j];
                j++;
            }
            k++;
        }

        while (i < tamanhoEsquerda) vetor[k++] = arrayEsquerda[i++];
        while (j < tamanhoDireita) vetor[k++] = arrayDireita[j++];
    }

    public void ordenar() {
        int n = vetor.length;

        // Ordena pequenas execuções (runs) de tamanho MIN_MERGE
        for (int i = 0; i < n; i += MIN_MERGE) {
            inserirSort(i, minimo(i + MIN_MERGE - 1, n - 1));
        }

        // Mescla as runs ordenadas
        for (int tamanho = MIN_MERGE; tamanho < n; tamanho = 2 * tamanho) {
            for (int esquerda = 0; esquerda < n; esquerda += 2 * tamanho) {
                int meio = esquerda + tamanho - 1;
                int direita = minimo(esquerda + 2 * tamanho - 1, n - 1);

                if (meio < direita) {
                    merge(esquerda, meio, direita);
                }
            }
        }
    }

    public int[] obterArrayOrdenado() {
        return vetor;
    }

}