import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] valores = new String[12];

        ArrayList<String> numeros = new ArrayList<>();
        ArrayList<String> letras = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            valores[i] = entrada.next();

            if (valores[i].matches("-?\\d+(\\.\\d+)?")) {
                numeros.add(valores[i]);
            } else {
                letras.add(valores[i]);
            }
        }

        System.out.println("\nSaída 1 - Ordem invertida:");

        for (int i = 11; i >= 0; i--) {
            System.out.print(valores[i] + " ");
        }

        Collections.reverse(numeros);
        Collections.reverse(letras);

        System.out.println("\n\nSaída 2 - Separados por tipo:");

        for (String numero : numeros) {
            System.out.print(numero + " ");
        }

        System.out.print("- ");

        for (String letra : letras) {
            System.out.print(letra + " ");
        }

        entrada.close();
    }
}