public class Ordenador {

    public static class Metricas {
        public long trocas = 0;
        public long comparacoes = 0;
    }

    public Metricas cocktailSort(long[] vetor) {
        Metricas m = new Metricas();
        boolean houveTroca = true;
        int inicio = 0;
        int fim = vetor.length - 1;

        while (houveTroca) {
            houveTroca = false;

            // Fase 1: Da esquerda para a direita (como o Bubble Sort)
            // Empurra o maior elemento para o final
            for (int i = inicio; i < fim; i++) {
                m.comparacoes++;
                if (vetor[i] > vetor[i + 1]) {
                    long temp = vetor[i];
                    vetor[i] = vetor[i + 1];
                    vetor[i + 1] = temp;
                    m.trocas++;
                    houveTroca = true;
                }
            }

            // Se nada foi trocado, já está ordenado
            if (!houveTroca) break;

            // Recua o "fim" porque o último elemento já está no lugar certo
            houveTroca = false;
            fim--;

            // Fase 2: Da direita para a esquerda
            // Traz o menor elemento para o início
            for (int i = fim - 1; i >= inicio; i--) {
                m.comparacoes++;
                if (vetor[i] > vetor[i + 1]) {
                    long temp = vetor[i];
                    vetor[i] = vetor[i + 1];
                    vetor[i + 1] = temp;
                    m.trocas++;
                    houveTroca = true;
                }
            }

            // Aumenta o "inicio" porque o primeiro elemento já está no lugar certo
            inicio++;
        }
        return m;
    }
}