public class Exercicio22 {
    public static void main(String[] args) {

        int numero = 1;

        for (int grupo = 1; grupo <= 20; grupo++) {

            System.out.print("(" + grupo + ", ");

            for (int i = 1; i <= 10; i++) {
                System.out.print(numero + " ");
                numero++;
            }

            System.out.println(")");
        }
    }
}