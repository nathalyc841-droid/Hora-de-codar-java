import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Total de eleitores: ");
        int total = entrada.nextInt();

        System.out.print("Quantidade de votos brancos: ");
        int brancos = entrada.nextInt();

        System.out.print("Quantidade de votos válidos: ");
        int validos = entrada.nextInt();

        System.out.print("Quantidade de votos nulos: ");
        int nulos = entrada.nextInt();

        double percentualBrancos = (brancos * 100.0) / total;
        double percentualValidos = (validos * 100.0) / total;
        double percentualNulos = (nulos * 100.0) / total;

        System.out.println("Votos brancos: " + percentualBrancos + "%");
        System.out.println("Votos válidos: " + percentualValidos + "%");
        System.out.println("Votos nulos: " + percentualNulos + "%");

        entrada.close();
    }
}