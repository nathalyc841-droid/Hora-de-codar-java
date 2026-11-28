import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Nome do produto: ");
        String produto = entrada.nextLine();

        System.out.print("Quantidade adquirida: ");
        int quantidade = entrada.nextInt();

        System.out.print("Preço unitário: ");
        double preco = entrada.nextDouble();

        double venda = quantidade * preco;

        double percentualDesconto;

        if (quantidade <= 5) {
            percentualDesconto = 0.02;
        } else if (quantidade <= 10) {
            percentualDesconto = 0.03;
        } else {
            percentualDesconto = 0.05;
        }

        double desconto = venda * percentualDesconto;
        double imposto = venda * 0.20;
        double total = venda - desconto + imposto;

        System.out.println("\n===== NOTA FISCAL =====");
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preço unitário: R$ " + preco);
        System.out.println("Valor da venda: R$ " + venda);
        System.out.println("Desconto: " + (percentualDesconto * 100) + "%");
        System.out.println("Valor do desconto: R$ " + desconto);
        System.out.println("Imposto (20%): R$ " + imposto);
        System.out.println("Total a pagar: R$ " + total);

        entrada.close();
    }
}