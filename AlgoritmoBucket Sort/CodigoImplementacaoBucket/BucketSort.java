public class BucketSort {
    private int[] array;
    private int tamanho;
    private Balde[] baldes;
    private long comparacoes = 0;
    private long trocas = 0;
    private long tempoExecucao = 0;

    public BucketSort(int[] arr) {
        this.array = arr;
        this.tamanho = arr.length;
        this.baldes = new Balde[10];
        for (int i = 0; i < 10; i++) {
            baldes[i] = new Balde();
        }
    }

    private int encontrarMaximo() {
        int max = array[0];
        for (int i = 1; i < tamanho; i++) {
            comparacoes++;
            if (array[i] > max) max = array[i];
        }
        return max;
    }

    public void ordenar() {
        long inicio = System.nanoTime();
        int max = encontrarMaximo();

        for (int i = 0; i < tamanho; i++) {
            int indiceBalde = (array[i] * 9) / max; 
            baldes[indiceBalde].adicionarElemento(array[i]);
            trocas++; // Movimentação para o balde
        }

        for (int i = 0; i < 10; i++) {
            baldes[i].ordenarElementos();
            this.comparacoes += baldes[i].getComparacoes();
            this.trocas += baldes[i].getTrocas();
        }

        int indiceArray = 0;
        for (int i = 0; i < 10; i++) {
            int[] elementosBalde = baldes[i].obterElementos();
            int tamanhoBalde = baldes[i].obterTamanho();

            for (int j = 0; j < tamanhoBalde; j++) {
                array[indiceArray] = elementosBalde[j];
                trocas++; // Movimentação de volta ao array
                indiceArray++;
            }
        }
        tempoExecucao = System.nanoTime() - inicio;
    }

    public int[] obterArrayOrdenado() { return array; }
    public long getComparacoes() { return comparacoes; }
    public long getTrocas() { return trocas; }
    public long getTempoExecucao() { return tempoExecucao; }
}