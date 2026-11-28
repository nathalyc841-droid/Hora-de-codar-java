import java.util.Scanner;

public class Exercicio04_Retangulo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a base: ");
        double base = entrada.nextDouble();

        System.out.print("Digite a altura: ");
        double altura = entrada.nextDouble();

        double area = base * altura;

        System.out.println("Área do retângulo: " + area);

        entrada.close();
    }
}