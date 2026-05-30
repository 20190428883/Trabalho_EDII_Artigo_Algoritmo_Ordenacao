import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String caminhoEntrada = "dados500_mil.txt";
        String caminhoMetricas = "metricas_comb_sort_vet500000_01.txt";
        String caminhoVetorOrdenado = "vetor_ordenado_comb_sort.txt";

        try {
            System.out.println("Lendo arquivo para Comb Sort...");
            long[] vetor = CombSort.lerVetorDoArquivo(caminhoEntrada);

            System.out.println("Iniciando a ordenação...");
            CombSort combSort = new CombSort(vetor);
            combSort.ordenar();

            System.out.println("Gerando relatórios...");
            String relatorio = CombSort.montarRelatorio(combSort);

            CombSort.salvarTexto(caminhoMetricas, relatorio);
            CombSort.salvarTexto(caminhoVetorOrdenado, CombSort.vetorParaTexto(vetor));

            System.out.println("\nProcesso concluído!");
            System.out.println(relatorio);

        } catch (IOException e) {
            System.err.println("Erro de E/S: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Erro na conversão de dados: " + e.getMessage());
        }
    }
}