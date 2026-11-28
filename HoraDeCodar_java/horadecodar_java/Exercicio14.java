import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int aprovados = 0;
        String resposta;

        do {
            double soma = 0;

            for (int i = 1; i <= 6; i++) {
                System.out.print("Digite a nota " + i + ": ");
                soma += entrada.nextDouble();
            }

            double media = soma / 6;

            System.out.println("Média final: " + media);

            if (media >= 6.5) {
                aprovados++;
                System.out.println("Aluno aprovado!");
            } else {
                System.out.println("Aluno não aprovado.");
            }

            System.out.print("Calcular a média de outro aluno Sim/Não? ");
            resposta = entrada.next();

        } while (resposta.equalsIgnoreCase("S"));

        System.out.println("Quantidade de alunos aprovados: " + aprovados);

        entrada.close();
    }
}