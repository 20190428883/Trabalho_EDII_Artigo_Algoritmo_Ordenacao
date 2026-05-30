public class QuickSorter {
    // Atributo: vetor de inteiros
    private int[] vetor;

    // Construtor
    public QuickSorter(int[] entrada) {
        this.vetor = entrada;
    }

    // Método público para iniciar a ordenação
    public void ordenar() {
        this.quickSort(0, vetor.length - 1);
    }

    // Método privado que implementa o algoritmo QuickSort
    private void quickSort(int inicio, int fim) {
        if (inicio < fim) {
            int indicePivo = particionar(inicio, fim);
            quickSort(inicio, indicePivo - 1);
            quickSort(indicePivo + 1, fim);
        }
    }

    // Método para particionar o vetor
    private int particionar(int inicio, int fim) {
        int pivo = vetor[fim];
        int i = inicio - 1;
        
        for (int j = inicio; j < fim; j++) {
            if (vetor[j] <= pivo) {
                i++;
                trocar(i, j);
            }
        }
        trocar(i + 1, fim);
        return i + 1;
    }

    // Método para trocar dois elementos
    private void trocar(int a, int b) {
        int temp = vetor[a];
        vetor[a] = vetor[b];
        vetor[b] = temp;
    }

    // Método para exibir o vetor
    public void exibir() {
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
    }

    // Programa principal
    
}