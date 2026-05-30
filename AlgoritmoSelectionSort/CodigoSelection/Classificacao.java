import java.io.*;
import java.util.*;
import java.util.regex.*;

public class Classificacao {
    
    private long[] vetor;
    private long comparacoes;
    private long trocas;
    private long tempoExecucaoNano;

    public Classificacao(long[] vetor) {
        this.vetor = vetor;
        this.comparacoes = 0;
        this.trocas = 0;
        this.tempoExecucaoNano = 0;
    }

    private void trocar(int i, int j) {
        long temp = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = temp;
        this.trocas++;
    }

    public void ordenar() {
        int tamanho = vetor.length;
        long inicio = System.nanoTime();

        for (int i = 0; i < tamanho - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < tamanho; j++) {
                this.comparacoes++;
                if (vetor[j] < vetor[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                trocar(i, minIndex);
            }
        }

        long fim = System.nanoTime();
        this.tempoExecucaoNano = fim - inicio;
    }

    // Getters para o relatório
    public long getComparacoes() { return comparacoes; }
    public long getTrocas() { return trocas; }
    public long getTempoExecucaoNano() { return tempoExecucaoNano; }
    public int getTamanhoVetor() { return vetor.length; }

    public static long[] lerVetorDoArquivo(String caminho) throws IOException {
        List<Long> lista = new ArrayList<>();
        Pattern pattern = Pattern.compile("-?\\d+");

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                Matcher matcher = pattern.matcher(linha);
                while (matcher.find()) {
                    lista.add(Long.parseLong(matcher.group()));
                }
            }
        }
        return lista.stream().mapToLong(Long::longValue).toArray();
    }

    public static void salvarTexto(String caminho, String conteudo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))) {
            bw.write(conteudo);
        }
    }

    public static String vetorParaTexto(long[] vetor) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < vetor.length; i++) {
            sb.append(vetor[i]);
            if (i < vetor.length - 1) sb.append(", ");
            if ((i + 1) % 20 == 0) sb.append("\n");
        }
        sb.append("\n]");
        return sb.toString();
    }

    public static String montarRelatorio(Classificacao c) {
        // Correção crucial: divisão por 1.000.000.000,0 para obter double
        double tempoEmSegundos = c.tempoExecucaoNano / 1_000_000_000.0;

        return "--- Métricas de Desempenho do Selection Sort ---\n" +
               "Tamanho do Vetor: " + c.getTamanhoVetor() + " elementos\n" +
               "Número de trocas (deslocamentos): " + c.getTrocas() + "\n" +
               "Número de comparações: " + c.getComparacoes() + "\n" +
               String.format("Tempo de execução: %.8f segundos\n", tempoEmSegundos);
    }
}