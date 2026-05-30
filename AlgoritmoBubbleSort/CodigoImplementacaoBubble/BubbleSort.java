import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class BubbleSort {
    private int[] numeros;
    private long comparacoes = 0;
    private long trocas = 0;
    private long tempoExecucao = 0;

    public BubbleSort(int[] n) {
        numeros = n;
    }

    public void ordenar() {
        long inicio = System.nanoTime();
        int i, j, aux;

        for (i = 0; i < numeros.length - 1; i++) {
            for (j = 0; j < numeros.length - i - 1; j++) {
                comparacoes++;
                if (numeros[j] > numeros[j + 1]) {
                    aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                    trocas++;
                }
            }
        }

        tempoExecucao = System.nanoTime() - inicio;
    }

    public void mostrar() {
        System.out.print("Vetor ordenado: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
    }

    public long getComparacoes() {
        return comparacoes;
    }

    public long getTrocas() {
        return trocas;
    }

    public long getTempoExecucao() {
        return tempoExecucao;
    }

    public int[] getNumeros() {
        return numeros;
    }

    public static int[] lerVetorDoArquivo(String caminho) throws IOException {
        String texto = Files.readString(Path.of(caminho), StandardCharsets.UTF_8).trim();

        texto = texto.replace("[", "").replace("]", "").trim();

        if (texto.isEmpty()) {
            return new int[0];
        }

        String[] partes = texto.split("\\s*,\\s*");
        int[] vetor = new int[partes.length];

        for (int i = 0; i < partes.length; i++) {
            vetor[i] = Integer.parseInt(partes[i]);
        }

        return vetor;
    }

    public static void salvarTexto(String caminho, String conteudo) throws IOException {
        Files.writeString(Path.of(caminho), conteudo, StandardCharsets.UTF_8);
    }

    public static String vetorParaTexto(int[] vetor) {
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

    public static String montarRelatorio(BubbleSort bubble) {
        return "--- Métricas de Desempenho do Bubble Sort ---\n" +
               "Tamanho do vetor: " + bubble.getNumeros().length + " elementos\n" +
               "Número de trocas: " + bubble.getTrocas() + "\n" +
               "Número de comparações: " + bubble.getComparacoes() + "\n" +
               String.format("Tempo de execução: %.8f segundos\n",
                       bubble.getTempoExecucao() / 1_000_000_000.0);
    }
}