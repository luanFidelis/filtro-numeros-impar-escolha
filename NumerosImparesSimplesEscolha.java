import java.util.Scanner;

public class NumerosImparesSimplesEscolha {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite quantos números deseja inserir:");
        int n = scanner.nextInt();
        int[] numeros = new int[n];

        System.out.println("Digite os números inteiros:");
        for (int i = 0; i < n; i++) {
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Números ímpares:");
        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.print(numeros[i] + " ");
            }
        }

        scanner.close();
    }

}
