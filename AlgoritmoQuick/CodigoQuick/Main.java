public class Main{
    public static void main(String[] args) {
        int[] numeros = { 34, 7, 23, 32, 5, 62 };
        QuickSorter ordenador = new QuickSorter(numeros);
        
        System.out.println("Vetor original:");
        ordenador.exibir();
        
        ordenador.ordenar();
        
        System.out.println("Vetor ordenado com QuickSort:");
        ordenador.exibir();
    }
}