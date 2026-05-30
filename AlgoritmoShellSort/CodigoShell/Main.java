
class Main {
    public static void main(String[] args) {
        int[] vetor = {64, 34, 25, 12, 22, 11, 90, 3, 5, 1};
        ShellSort shellSort = new ShellSort();

        System.out.print("Vetor antes da ordenação: ");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();

        // Ordenando o vetor
        shellSort.ordenar(vetor);

        System.out.print("Vetor após a ordenação: ");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
    }
}
