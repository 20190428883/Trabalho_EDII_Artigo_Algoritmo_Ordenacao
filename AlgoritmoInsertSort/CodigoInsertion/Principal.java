import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Principal {

    public static void main(String[] args) {
        String caminhoEntrada = "dados500_mil.txt"; // coloque o arquivo na mesma pasta do projeto
        String caminhoMetricas = "metricas_insertion_sort_vet500000_02.txt";
        String caminhoVetorOrdenado = "vetor_ordenado.txt";

        try {
            long[] vetor = lerVetorDoArquivo(caminhoEntrada);

            Ordenador ordenador = new Ordenador();

            long inicioTempo = System.nanoTime();
            Ordenador.Metricas metricas = ordenador.insertionSort(vetor);
            long fimTempo = System.nanoTime();

            double tempoExecucaoSegundos = (fimTempo - inicioTempo) / 1_000_000_000.0;

            String conteudoMetricas =
                    "--- Métricas de Desempenho do Insertion Sort ---\n" +
                    "Tamanho do vetor: " + vetor.length + " elementos\n" +
                    "Número de trocas (deslocamentos): " + metricas.trocas + "\n" +
                    "Número de comparações: " + metricas.comparacoes + "\n" +
                    String.format("Tempo de execução: %.8f segundos\n", tempoExecucaoSegundos);

            Files.writeString(Paths.get(caminhoMetricas), conteudoMetricas, StandardCharsets.UTF_8);

            // Opcional: salva o vetor já ordenado em outro arquivo
            Files.writeString(Paths.get(caminhoVetorOrdenado), vetorParaTexto(vetor), StandardCharsets.UTF_8);

            System.out.println("Métricas salvas com sucesso em: " + caminhoMetricas);
            System.out.println("Vetor ordenado salvo com sucesso em: " + caminhoVetorOrdenado);
            System.out.println(conteudoMetricas);

        } catch (IOException e) {
            System.err.println("Erro ao ler ou gravar arquivos: " + e.getMessage());
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.err.println("Erro ao converter um valor do arquivo para long: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static long[] lerVetorDoArquivo(String caminho) throws IOException {
        String texto = Files.readString(Path.of(caminho), StandardCharsets.UTF_8).trim();

        // Remove colchetes caso o arquivo esteja no formato: [1, 2, 3]
        texto = texto.replace("[", "").replace("]", "").trim();

        if (texto.isEmpty()) {
            return new long[0];
        }

        String[] partes = texto.split("\\s*,\\s*");
        long[] vetor = new long[partes.length];

        for (int i = 0; i < partes.length; i++) {
            vetor[i] = Long.parseLong(partes[i]);
        }

        return vetor;
    }

    private static String vetorParaTexto(long[] vetor) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < vetor.length; i++) {
            sb.append(vetor[i]);
            if (i < vetor.length - 1) {
                sb.append(", ");
            }
            if ((i + 1) % 20 == 0) {
                sb.append("\n");
            }
        }
        sb.append("\n]");
        return sb.toString();
    }
}