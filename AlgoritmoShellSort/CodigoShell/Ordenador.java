public class Ordenador {

    // Classe para armazenar os resultados dos testes
    public static class Metricas {
        long trocas = 0;
        long comparacoes = 0;
    }

    public Metricas shellSort(long[] vetor) {
        Metricas m = new Metricas();
        int n = vetor.length;

        // O 'h' é o intervalo (gap) entre os elementos
        // Começamos com um intervalo grande e vamos reduzindo
        for (int h = n / 2; h > 0; h /= 2) {
            
            // Realiza um "insertion sort" para este intervalo h
            for (int i = h; i < n; i++) {
                long chave = vetor[i];
                int j = i;

                m.comparacoes++; 
                while (j >= h && vetor[j - h] > chave) {
                    m.trocas++; // Contamos o deslocamento como troca
                    vetor[j] = vetor[j - h];
                    j -= h;
                    if (j >= h) m.comparacoes++; // Comparação do próximo loop
                }
                vetor[j] = chave;
            }
        }
        return m;
    }
}