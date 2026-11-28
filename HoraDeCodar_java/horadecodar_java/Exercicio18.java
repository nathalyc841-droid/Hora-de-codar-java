import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double salarioFixo = 5000.00;

        System.out.print("Quantidade de carros vendidos: ");
        int carros = entrada.nextInt();

        System.out.print("Valor total das vendas: ");
        double vendas = entrada.nextDouble();

        System.out.print("Comissão fixa por carro: ");
        double comissao = entrada.nextDouble();

        double comissaoTotal = carros * comissao;
        double percentual = vendas * 0.05;

        double salarioFinal = salarioFixo + comissaoTotal + percentual;

        System.out.println("Salário fixo: R$ " + salarioFixo);
        System.out.println("Comissão por carros: R$ " + comissaoTotal);
        System.out.println("5% das vendas: R$ " + percentual);
        System.out.println("Salário final: R$ " + salarioFinal);

        entrada.close();
    }
}