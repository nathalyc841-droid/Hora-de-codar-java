import java.util.Scanner;
import java.time.Year;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Número do empregado: ");
        int codigo = entrada.nextInt();

        System.out.print("Ano de nascimento: ");
        int nascimento = entrada.nextInt();

        System.out.print("Ano de ingresso na empresa: ");
        int ingresso = entrada.nextInt();

        int anoAtual = Year.now().getValue();

        int idade = anoAtual - nascimento;
        int tempoTrabalho = anoAtual - ingresso;

        System.out.println("Código: " + codigo);
        System.out.println("Idade: " + idade);
        System.out.println("Tempo de trabalho: " + tempoTrabalho);

        if (idade >= 65 ||
            tempoTrabalho >= 30 ||
            (idade >= 60 && tempoTrabalho >= 25)) {

            System.out.println("Requerer aposentadoria");

        } else {
            System.out.println("Não requerer");
        }

        entrada.close();
    }
}