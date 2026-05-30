public class RadixSort {
    private int[] vetor;
    private int tamanho;

    // Construtor
    public RadixSort(int[] array) {
        this.vetor = array;
        this.tamanho = array.length;
    }

    // Método para encontrar o maior elemento do vetor
    private int encontrarMaior() {
        int maior = vetor[0];
        for (int i = 1; i < tamanho; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
            }
        }
        return maior;
    }

    // Ordenação por contagem para cada dígito (exp é 1, 10, 100...)
    private void ordenacaoPorContagem(int exp) {
        int[] saida = new int[tamanho];
        int[] contagem = new int[10]; // 0 a 9

        // Armazena a contagem de ocorrências
        for (int i = 0; i < tamanho; i++) {
            int digito = (vetor[i] / exp) % 10;
            contagem[digito]++;
        }

        // Modifica contagem para ter as posições reais no array de saída
        for (int i = 1; i < 10; i++) {
            contagem[i] += contagem[i - 1];
        }

        // Constrói o array de saída (percorrendo de trás para frente para manter estabilidade)
        for (int i = tamanho - 1; i >= 0; i--) {
            int digito = (vetor[i] / exp) % 10;
            saida[contagem[digito] - 1] = vetor[i];
            contagem[digito]--;
        }

        // Copia para o vetor original
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = saida[i];
        }
    }

    public void ordenar() {
        int maior = encontrarMaior();

        // Loop para cada dígito. exp é 10^i
        for (int exp = 1; maior / exp > 0; exp *= 10) {
            ordenacaoPorContagem(exp);
        }
    }

    public void exibirVetor() {
        for (int i = 0; i < tamanho; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
    }

    
}