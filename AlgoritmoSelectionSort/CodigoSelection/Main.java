import java.io.IOException;

class Main {
    public static void main(String[] args) {
        // Ajuste os nomes dos arquivos conforme sua necessidade
        String caminhoEntrada = "dados500_mil.txt";
        String caminhoMetricas = "metricas_selection_sort_vet500000_03.txt";
        String caminhoVetorOrdenado = "vetor_ordenado_selection_sort.txt";

        try {
            System.out.println("Lendo arquivo...");
            long[] vetor = Classificacao.lerVetorDoArquivo(caminhoEntrada);

            System.out.println("Iniciando a ordenação Selection Sort...");
            Classificacao selection = new Classificacao(vetor);
            selection.ordenar();

            System.out.println("Gerando relatórios...");
            String relatorio = Classificacao.montarRelatorio(selection);

            Classificacao.salvarTexto(caminhoMetricas, relatorio);
            Classificacao.salvarTexto(caminhoVetorOrdenado, Classificacao.vetorParaTexto(vetor));

            System.out.println("\nMétricas salvas em: " + caminhoMetricas);
            System.out.println("Vetor ordenado salvo em: " + caminhoVetorOrdenado);
            System.out.println("\n" + relatorio);

        } catch (IOException e) {
            System.err.println("Erro ao ler ou gravar arquivos: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Erro de conversão numérica: " + e.getMessage());
        }
    }
}