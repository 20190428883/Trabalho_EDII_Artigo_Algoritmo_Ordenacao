
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GnomeSort gnome = new GnomeSort();

        System.out.print("Digite o tamanho do vetor: ");
        int n = scanner.nextInt();

        int[] vetor = new int[n];

        // Lendo os elementos do vetor 
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o elemento " + (i + 1) + ": ");
            vetor[i] = scanner.nextInt();
        }

        // Ordenando o vetor 
        gnome.ordenar(vetor, n);

        // Imprimindo o vetor ordenado 
        System.out.print("Vetor ordenado: ");
        gnome.imprimirVetor(vetor, n);
        
        scanner.close();
    }
}
