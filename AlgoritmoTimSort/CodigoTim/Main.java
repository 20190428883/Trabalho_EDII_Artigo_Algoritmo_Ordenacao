public class Main {
    public static void main(String[] args) {
        int[] array = {64, 34, 25, 12, 22, 11, 90, 88, 45, 2};
        TimSort timSort = new TimSort(array);

        System.out.print("Array original: ");
        for (int n : array) System.out.print(n + " ");
        System.out.println();

        timSort.ordenar();

        System.out.print("Array ordenado: ");
        for (int n : timSort.obterArrayOrdenado()) System.out.print(n + " ");
        System.out.println();
    }
}
