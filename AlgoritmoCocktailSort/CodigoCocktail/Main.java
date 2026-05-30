
import java.util.Scanner;

public class Main {
      public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int n = scanner.nextInt();

        CocktailSort ordenacao = new CocktailSort(n);
        ordenacao.preencherVetor();
        ordenacao.ordenar();
        ordenacao.exibirVetor();

        scanner.close();
    }
}
