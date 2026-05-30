import java.io.*;
import java.util.*;
import java.util.regex.*;

public class CombSort {
    
    private long[] vetor;
    private long comparacoes;
    private long trocas;
    private long tempoExecucaoNano;
    private final double fatorEncolhimento = 1.3;

    public CombSort(long[] vetor) {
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
        int gap = tamanho;
        boolean houveTroca = true;
        
        long inicio = System.nanoTime();

        while (gap > 1 || houveTroca) {
            gap = (int) (gap / fatorEncolhimento);
            if (gap < 1) {
                gap = 1;
            }

            houveTroca = false;
            
            for (int i = 0; i < (tamanho - gap); i++) {
                this.comparacoes++; // Contabiliza a comparação if
                if (vetor[i] > vetor[i + gap]) {
                    trocar(i, i + gap);
                    houveTroca = true;
                }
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

    public static String montarRelatorio(CombSort cs) {
        double tempoEmSegundos = cs.tempoExecucaoNano / 1_000_000_000.0;

        return "--- Métricas de Desempenho do Comb Sort ---\n" +
               "Tamanho do Vetor: " + cs.getTamanhoVetor() + " elementos\n" +
               "Número de trocas (permutações): " + cs.getTrocas() + "\n" +
               "Número de comparações: " + cs.getComparacoes() + "\n" +
               String.format("Tempo de execução: %.8f segundos\n", tempoEmSegundos);
    }
}