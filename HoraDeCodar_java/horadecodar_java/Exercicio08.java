import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double primeiro = entrada.nextDouble();

        double segundo;

        do {
            System.out.print("Digite um segundo valor positivo: ");
            segundo = entrada.nextDouble();
        } while (segundo <= 0);

        double resultado = primeiro / segundo;

        System.out.println("Resultado da divisão: " + resultado);

        entrada.close();
    }
}