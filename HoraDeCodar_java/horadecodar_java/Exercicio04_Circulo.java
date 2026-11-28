import java.util.Scanner;

public class Exercicio04_Circulo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o raio: ");
        double raio = entrada.nextDouble();

        double area = Math.PI * raio * raio;

        System.out.println("Área do círculo: " + area);

        entrada.close();
    }
}
