
class GnomeSort {
    // Método para ordenar um vetor utilizando Gnome Sort 
    public void ordenar(int[] vetor, int n) {
        int pos = 0;

        while (pos < n) {
            if (pos == 0 || vetor[pos] >= vetor[pos - 1]) {
                pos = pos + 1;
            } else {
                // Troca os elementos 
                int temp = vetor[pos];
                vetor[pos] = vetor[pos - 1];
                vetor[pos - 1] = temp;
                pos = pos - 1;
            }
        }
    }

    // Método para imprimir o vetor 
    public void imprimirVetor(int[] vetor, int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
    }
}