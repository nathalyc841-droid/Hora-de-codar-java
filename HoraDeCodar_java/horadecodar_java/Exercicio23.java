public class Exercicio23 {
    public static void main(String[] args) {

        for (int grupo = 1; grupo <= 20; grupo++) {

            System.out.print("(" + grupo + ", ");

            for (int numero = 1; numero <= 10; numero++) {
                System.out.print(numero + " ");
            }

            System.out.println(")");
        }
    }
}