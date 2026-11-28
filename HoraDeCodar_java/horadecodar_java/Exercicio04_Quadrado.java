import java.util.Scanner;

public class Exercicio04_Quadrado {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o lado: ");
        double lado = entrada.nextDouble();

        double area = lado * lado;

        System.out.println("Área do quadrado: " + area);

        entrada.close();
    }
}
