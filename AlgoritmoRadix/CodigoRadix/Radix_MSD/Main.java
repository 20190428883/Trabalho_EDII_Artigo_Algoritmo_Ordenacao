

public class Main {
    public static void main(String[] args) {
        int[] numeros = {170, 45, 75, 90, 802, 24, 2, 66};
        RadixSortMSD radixMSD = new RadixSortMSD(numeros);

        System.out.println("Vetor original:");
        radixMSD.imprimirVetor();

        radixMSD.ordenar();

        System.out.println("Vetor após ordenação MSD:");
        radixMSD.imprimirVetor();
    }
}
