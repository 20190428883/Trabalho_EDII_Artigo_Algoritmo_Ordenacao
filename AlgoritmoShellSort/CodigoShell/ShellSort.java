public class ShellSort {
    // Método traduzido do pseudocódigo (Nota: ele não é chamado na lógica original de ordenação abaixo, 
    // pois o ShellSort faz deslocamentos em vez de trocas simples, mas mantive para fidelidade).
    public void trocar(int[] vetor, int i, int j) {
        int temp = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = temp;
    }

    // Método principal de ordenação
    public void ordenar(int[] vetor) {
        int tamanho = vetor.length;
        int gap, i, j, temp;

        // Inicia com gap = n/2 e reduz pela metade a cada iteração
        for (gap = tamanho / 2; gap > 0; gap = gap / 2) {
            
            // Faz um Insertion Sort modificado para este gap
            for (i = gap; i < tamanho; i = i + 1) {
                temp = vetor[i];
                j = i;

                // Move os elementos que estão desordenados em relação ao gap
                while (j >= gap && vetor[j - gap] > temp) {
                    vetor[j] = vetor[j - gap];
                    j = j - gap;
                }

                // Coloca o temp na posição correta
                vetor[j] = temp;
            }
        }
    }

    // Método de execução principal (substitui a classe Principal e o inicio())
    
}