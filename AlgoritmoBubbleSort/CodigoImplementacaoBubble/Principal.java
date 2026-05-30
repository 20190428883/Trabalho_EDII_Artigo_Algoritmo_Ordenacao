import java.io.IOException;

public class Principal {
    public static void main(String[] args) {
        String caminhoEntrada = "dados500_mil.txt";
        String caminhoMetricas = "metricas_bubble_sort_vet500000_03.txt";
        String caminhoVetorOrdenado = "vetor_ordenado_bubble_sort.txt";

        try {
            int[] vetor = BubbleSort.lerVetorDoArquivo(caminhoEntrada);

            BubbleSort bubble = new BubbleSort(vetor);
            bubble.ordenar();

            String relatorio = BubbleSort.montarRelatorio(bubble);

            BubbleSort.salvarTexto(caminhoMetricas, relatorio);
            BubbleSort.salvarTexto(caminhoVetorOrdenado, BubbleSort.vetorParaTexto(vetor));

            System.out.println("Métricas salvas em: " + caminhoMetricas);
            System.out.println("Vetor ordenado salvo em: " + caminhoVetorOrdenado);
            System.out.println(relatorio);

        } catch (IOException e) {
            System.err.println("Erro ao ler ou gravar arquivos: " + e.getMessage());
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.err.println("Erro ao converter um valor do arquivo para int: " + e.getMessage());
            e.printStackTrace();
        }
    }
}