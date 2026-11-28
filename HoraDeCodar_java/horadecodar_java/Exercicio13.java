import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int primeiro = entrada.nextInt();

        System.out.print("Digite o segundo número: ");
        int segundo = entrada.nextInt();

        int soma = 0;
        int quantidade = 0;

        for (int i = primeiro; i <= segundo; i++) {
            soma += i;
            quantidade++;
        }

        double media = (double) soma / quantidade;

        System.out.println("Média aritmética: " + media);

        entrada.close();
    }
}