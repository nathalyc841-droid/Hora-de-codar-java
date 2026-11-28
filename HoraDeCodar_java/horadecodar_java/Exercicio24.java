import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Horas trabalhadas no mês: ");
        double horas = entrada.nextDouble();

        System.out.print("Salário por hora: ");
        double valorHora = entrada.nextDouble();

        double salario;

        if (horas > 160) {
            double horasNormais = 160;
            double horasExtras = horas - 160;

            double valorNormal = horasNormais * valorHora;
            double valorExtra = horasExtras * valorHora * 1.5;

            salario = valorNormal + valorExtra;

        } else {
            salario = horas * valorHora;
        }

        System.out.println("Salário total: R$ " + salario);

        entrada.close();
    }
}