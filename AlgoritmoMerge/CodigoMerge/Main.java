public class Main {
    public static void main(String[] args) {
        int[] numeros = {38, 27, 43, 3, 9, 82};
        
        System.out.print("Array original: ");
        for (int numero : numeros) {
            System.out.print(numero + " ");
        }
        System.out.println();

        Merge ms = new Merge();
        ms.ordenar(numeros, 0, numeros.length - 1);

        System.out.print("Array ordenado com Merge Sort: ");
        for (int numero : numeros) {
            System.out.print(numero + " ");
        }
        System.out.println();
    }
}
