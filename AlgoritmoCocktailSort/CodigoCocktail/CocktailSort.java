import java.util.Scanner;

class CocktailSort {
    private int[] vetor;
    private int tamanho;

    // Construtor para inicializar o vetor e seu tamanho 
    public CocktailSort(int n) {
        this.tamanho = n;
        this.vetor = new int[n];
    }

    // Método para preencher o vetor com valores 

    public void preencherVetor() {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < this.tamanho; i++) {
            System.out.print("Digite o valor para a posição " + i + ": ");
            this.vetor[i] = scanner.nextInt();
        }
        scanner.close();
    }

    // Método para realizar o Cocktail Sort 
    public void ordenar() {
        boolean trocado = true;
        int inicio = 0;
        int fim = this.tamanho - 1;

        while (trocado) {
            trocado = false;

            // Movimento da esquerda para a direita 
            for (int i = inicio; i < fim; i++) {
                if (this.vetor[i] > this.vetor[i + 1]) {
                    int temp = this.vetor[i];
                    this.vetor[i] = this.vetor[i + 1];
                    this.vetor[i + 1] = temp;
                    trocado = true;
                }
            }

            // Se não houve troca, a lista está ordenada 
            
            if (!trocado) {
                break;
            }

            // Reduz o fim pois o maior elemento já está na posição correta
            fim--;
            trocado = false;

            // Movimento da direita para a esquerda 
            for (int i = fim; i > inicio; i--) {
                if (this.vetor[i] < this.vetor[i - 1]) {
                    int temp = this.vetor[i];
                    this.vetor[i] = this.vetor[i - 1];
                    this.vetor[i - 1] = temp;
                    trocado = true;
                }
            }

            // Aumenta o início 
            inicio++;
        }
    }

    // Método para exibir o vetor ordenado 
    public void exibirVetor() {
        System.out.print("Vetor ordenado: ");
        for (int i = 0; i < this.tamanho; i++) {
            System.out.print(this.vetor[i] + " ");
        }
        System.out.println();
    }

    

  
}