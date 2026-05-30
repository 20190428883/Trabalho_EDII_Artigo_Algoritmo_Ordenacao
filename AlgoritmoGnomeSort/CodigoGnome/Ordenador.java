public class Ordenador {

    public static class Metricas {
        public long trocas = 0;
        public long comparacoes = 0;
    }

    public Metricas gnomeSort(long[] vetor) {
        Metricas m = new Metricas();
        int n = vetor.length;
        int index = 0;

        while (index < n) {
            // Se for o primeiro elemento, vai para o próximo
            if (index == 0) {
                index++;
            }

            m.comparacoes++;
            // Se a ordem estiver correta, avança
            if (vetor[index] >= vetor[index - 1]) {
                index++;
            } else {
                // Se estiver errada, troca e volta uma posição
                m.trocas++;
                long temp = vetor[index];
                vetor[index] = vetor[index - 1];
                vetor[index - 1] = temp;
                index--;
            }
        }
        return m;
    }
}