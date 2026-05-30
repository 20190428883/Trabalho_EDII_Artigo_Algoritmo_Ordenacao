public class Main {
    public static void main(String[] args) {
        int[] numeros = {64, 34, 25, 12, 22, 11, 90};
        BucketSort ordenador = new BucketSort(numeros);

        System.out.print("Array original: ");
        for (int n : numeros) System.out.print(n + " ");
        System.out.println();

        ordenador.ordenar();

        System.out.print("Array ordenado: ");
        for (int n : ordenador.obterArrayOrdenado()) System.out.print(n + " ");
        System.out.println();

        System.out.println(ordenador.getComparacoes());
        System.out.println(ordenador.getTempoExecucao());
        System.out.println(ordenador.getTrocas());
    }
}
