import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Principal {

    public static void main(String[] args) {
        // Lista de arquivos conforme sua pasta
        String[] arquivos = {"5", "100", "1000", "10_mil", "50_mil", "100_mil", "500_mil"};

        for (String sufixo : arquivos) {
            executarCocktailSort(sufixo);
        }
        System.out.println("\n--- FIM DOS TESTES DE COCKTAIL SORT ---");
    }

    private static void executarCocktailSort(String sufixo) {
        String caminhoEntrada = "dados" + sufixo + ".txt";
        String caminhoMetricas = "metricas_cocktailsort_" + sufixo + ".txt";

        try {
            System.out.print("Lendo " + caminhoEntrada + "... ");
            long[] vetor = lerVetorDoArquivo(caminhoEntrada);
            
            Ordenador ordenador = new Ordenador();
            
            System.out.print("Ordenando com Cocktail Sort... ");
            long inicio = System.nanoTime();
            Ordenador.Metricas m = ordenador.cocktailSort(vetor);
            long fim = System.nanoTime();

            double tempo = (fim - inicio) / 1_000_000_000.0;

            String resultado = "--- COCKTAIL SORT ---\n" +
                               "Arquivo: " + caminhoEntrada + "\n" +
                               "Tamanho: " + vetor.length + "\n" +
                               "Comparações: " + m.comparacoes + "\n" +
                               "Trocas: " + m.trocas + "\n" +
                               String.format("Tempo: %.8f segundos\n", tempo);

            Files.writeString(Paths.get(caminhoMetricas), resultado, StandardCharsets.UTF_8);
            System.out.println("OK! (" + String.format("%.4f", tempo) + "s)");

        } catch (IOException e) {
            System.err.println("Erro: Arquivo " + caminhoEntrada + " não encontrado.");
        }
    }

    private static long[] lerVetorDoArquivo(String caminho) throws IOException {
        String texto = Files.readString(Path.of(caminho), StandardCharsets.UTF_8).trim();
        texto = texto.replace("[", "").replace("]", "").trim();
        if (texto.isEmpty()) return new long[0];
        String[] partes = texto.split("\\s*,\\s*");
        long[] vetor = new long[partes.length];
        for (int i = 0; i < partes.length; i++) {
            vetor[i] = Long.parseLong(partes[i]);
        }
        return vetor;
    }
}