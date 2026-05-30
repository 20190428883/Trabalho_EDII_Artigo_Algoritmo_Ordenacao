
public class RadixSortMSD {
    private int[] vetor;
    private int tamanho;

    public RadixSortMSD(int[] arr) {
        this.vetor = arr;
        this.tamanho = arr.length;
    }

    public void ordenar() {
        int maximo = encontrarMaximo();
        int numDigitos = contarDigitos(maximo);
        // Inicia a recursão pelo dígito mais alto
        ordenarMSD(0, tamanho - 1, numDigitos - 1);
    }

    private void ordenarMSD(int inicio, int fim, int posicao) {
        // Caso base
        if (posicao < 0 || inicio >= fim) {
            return;
        }

        int[] contador = new int[11]; // Usamos 11 para facilitar o controle de intervalos
        int[] saida = new int[fim - inicio + 1];

        // 1. Frequência
        for (int i = inicio; i <= fim; i++) {
            int digito = obterDigito(vetor[i], posicao);
            contador[digito + 1]++;
        }

        // 2. Posições acumuladas
        for (int i = 1; i < 11; i++) {
            contador[i] += contador[i - 1];
        }

        // 3. Construir saída
        for (int i = inicio; i <= fim; i++) {
            int digito = obterDigito(vetor[i], posicao);
            saida[contador[digito]] = vetor[i];
            contador[digito]++;
        }

        // 4. Copiar de volta
        for (int i = 0; i < saida.length; i++) {
            vetor[inicio + i] = saida[i];
        }

        // 5. Recursão para cada balde (dígitos 0-9)
        // O array 'contador' agora contém os limites dos baldes
        for (int i = 0; i < 10; i++) {
            int bucketInicio = (i == 0) ? 0 : contador[i - 1];
            int bucketFim = contador[i] - 1;
            
            if (bucketFim > bucketInicio) {
                ordenarMSD(inicio + bucketInicio, inicio + bucketFim, posicao - 1);
            }
        }
    }

    private int encontrarMaximo() {
        int max = vetor[0];
        for (int i = 1; i < tamanho; i++) {
            if (vetor[i] > max) max = vetor[i];
        }
        return max;
    }

    private int contarDigitos(int num) {
        if (num == 0) return 1;
        return (int) Math.log10(num) + 1;
    }

    private int obterDigito(int num, int pos) {
        return (num / (int) Math.pow(10, pos)) % 10;
    }

    public void imprimirVetor() {
        for (int i = 0; i < tamanho; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
    }

    
}