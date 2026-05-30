class Ordenador {
    
    // Classe auxiliar para podermos retornar dois valores de uma vez
    public static class Metricas {
        public long comparacoes = 0;
        public long trocas = 0;
    }

    // Método para ordenar um vetor usando Insertion Sort
    public Metricas insertionSort(long[] vetor) {
        Metricas metricas = new Metricas();
        long tamanho = vetor.length;

        for (long i = 1; i < tamanho; i++) {
            long chave = vetor[Math.toIntExact(i)];
            long j = i - 1;

            // Laço de repetição reestruturado para contar comparações precisamente
            while (j >= 0) {
                metricas.comparacoes++; // Contabiliza a comparação: vetor[j] > chave
                
                if (vetor[Math.toIntExact(j)] > chave) {
                    // Move os elementos que são maiores que a chave uma posição à frente
                    vetor[Math.toIntExact(j + 1)] = vetor[Math.toIntExact(j)];
                    metricas.trocas++; // Contabiliza o deslocamento (troca)
                    j--;
                } else {
                    // Posição encontrada, interrompe o laço
                    break;
                }
            }
            vetor[Math.toIntExact(j + 1)] = chave;
        }
        
        return metricas;
    }
}
