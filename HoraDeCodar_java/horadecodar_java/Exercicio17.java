import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o custo de fábrica: ");
        double custo = entrada.nextDouble();

        double distribuidor = custo * 0.28;
        double impostos = custo * 0.45;

        double valorFinal = custo + distribuidor + impostos;

        System.out.println("Custo de fábrica: R$ " + custo);
        System.out.println("Distribuidor: R$ " + distribuidor);
        System.out.println("Impostos: R$ " + impostos);
        System.out.println("Custo final: R$ " + valorFinal);

        entrada.close();
    }
}