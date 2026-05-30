public class Balde {
    private int[] elementos;
    private int tamanho;
    private long comparacoes = 0;
    private long trocas = 0;

    public Balde() {
        this.elementos = new int[100];
        this.tamanho = 0;
    }

    public void adicionarElemento(int elemento) {
        if (tamanho < elementos.length) {
            elementos[tamanho] = elemento;
            tamanho++;
        }
    }

    public void ordenarElementos() {
        for (int i = 1; i < tamanho; i++) {
            int chave = elementos[i];
            int j = i - 1;
            
            while (j >= 0) {
                comparacoes++;
                if (elementos[j] > chave) {
                    elementos[j + 1] = elementos[j];
                    trocas++; // Consideramos o deslocamento como troca/movimentação
                    j--;
                } else {
                    break;
                }
            }
            elementos[j + 1] = chave;
            trocas++; // Inserção da chave
        }
    }

    public int[] obterElementos() { return elementos; }
    public int obterTamanho() { return tamanho; }
    public long getComparacoes() { return comparacoes; }
    public long getTrocas() { return trocas; }
}