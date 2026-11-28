import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double soma = 0;

        double[] numeros = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            numeros[i] = entrada.nextDouble();

            soma += numeros[i];
        }

        System.out.println("Valores informados:");

        for (int i = 0; i < 10; i++) {
            System.out.println(numeros[i]);
        }

        double media = soma / 10;

        System.out.println("Média: " + media);

        entrada.close();
    }
}