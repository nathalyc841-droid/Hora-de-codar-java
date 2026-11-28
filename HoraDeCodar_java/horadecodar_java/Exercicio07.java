import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        int a = entrada.nextInt();

        System.out.print("Digite o segundo valor: ");
        int b = entrada.nextInt();

        System.out.print("Digite o terceiro valor: ");
        int c = entrada.nextInt();

        int menor = Math.min(a, Math.min(b, c));
        int soma = a + b + c - menor;

        System.out.println("Soma dos dois maiores: " + soma);

        entrada.close();
    }
}