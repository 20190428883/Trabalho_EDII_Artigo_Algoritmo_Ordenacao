import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Principal {

    public static void main(String[] args) {
        // Lista com os sufixos dos seus arquivos conforme a imagem
        String[] testes = {"5", "100", "1000", "10_mil", "50_mil", "100_mil", "500_mil"};

        for (String nome : testes) {
            executarTeste(nome);
        }
        
        System.out.println("\n--- TODOS OS TESTES FORAM CONCLUÍDOS ---");
    }

    private static void executarTeste(String sufixo) {
        String caminhoEntrada = "dados" + sufixo + ".txt";
        String caminhoMetricas = "metricas_shellsort_" + sufixo + ".txt";
        String caminhoVetorOrdenado = "vetor_ordenado_shell_" + sufixo + ".txt";

        try {
            System.out.println("---------------------------------------");
            System.out.println("Processando: " + caminhoEntrada);
            
            long[] vetor = lerVetorDoArquivo(caminhoEntrada);
            Ordenador ordenador = new Ordenador();

            long inicioTempo = System.nanoTime();
            Ordenador.Metricas metricas = ordenador.shellSort(vetor);
            long fimTempo = System.nanoTime();

            double tempoExecucaoSegundos = (fimTempo - inicioTempo) / 1_000_000_000.0;

            String conteudoMetricas =
                    "--- Métricas de Desempenho do Shell Sort ---\n" +
                    "Arquivo: " + caminhoEntrada + "\n" +
                    "Tamanho do vetor: " + vetor.length + " elementos\n" +
                    "Número de trocas (deslocamentos): " + metricas.trocas + "\n" +
                    "Número de comparações: " + metricas.comparacoes + "\n" +
                    String.format("Tempo de execução: %.8f segundos\n", tempoExecucaoSegundos);

            Files.writeString(Paths.get(caminhoMetricas), conteudoMetricas, StandardCharsets.UTF_8);
            Files.writeString(Paths.get(caminhoVetorOrdenado), vetorParaTexto(vetor), StandardCharsets.UTF_8);

            System.out.println(conteudoMetricas);

        } catch (IOException e) {
            System.err.println("Erro: Arquivo " + caminhoEntrada + " não encontrado na pasta.");
        } catch (Exception e) {
            System.err.println("Erro inesperado no arquivo " + sufixo + ": " + e.getMessage());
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

    private static String vetorParaTexto(long[] vetor) {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < vetor.length; i++) {
            sb.append(vetor[i]).append(i < vetor.length - 1 ? ", " : "");
            if ((i + 1) % 20 == 0) sb.append("\n");
        }
        return sb.append("\n]").toString();
    }
}