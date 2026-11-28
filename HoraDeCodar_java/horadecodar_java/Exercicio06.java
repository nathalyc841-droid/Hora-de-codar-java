import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        int a = entrada.nextInt();

        System.out.print("Digite o segundo valor: ");
        int b = entrada.nextInt();

        System.out.print("Digite o terceiro valor: ");
        int c = entrada.nextInt();

        int maior = a;

        if (b > maior) {
            maior = b;
        }

        if (c > maior) {
            maior = c;
        }

        System.out.println("Maior valor: " + maior);

        entrada.close();
    }
}