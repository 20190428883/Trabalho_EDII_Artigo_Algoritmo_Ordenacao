public class Main {
    public static void main(String[] args) {
        int[] numeros = {170, 45, 75, 90, 802, 24, 2, 66};
        RadixSort radix = new RadixSort(numeros);

        System.out.print("Vetor original: ");
        radix.exibirVetor();

        radix.ordenar();

        System.out.print("Vetor ordenado (LSD): ");
        radix.exibirVetor();
    }
}
