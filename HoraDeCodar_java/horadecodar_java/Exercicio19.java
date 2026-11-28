import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o lado A: ");
        double a = entrada.nextDouble();

        System.out.print("Digite o lado B: ");
        double b = entrada.nextDouble();

        System.out.print("Digite o lado C: ");
        double c = entrada.nextDouble();

        if (a > 0 && b > 0 && c > 0 &&
            a < b + c &&
            b < a + c &&
            c < a + b) {

            System.out.println("Os valores formam um triângulo.");

        } else {
            System.out.println("Os valores não formam um triângulo.");
        }

        entrada.close();
    }
}