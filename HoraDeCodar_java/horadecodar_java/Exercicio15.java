public class Exercicio15 {
    public static void main(String[] args) {

        double anacleto = 1.50;
        double felisberto = 1.10;

        int anos = 0;

        while (felisberto <= anacleto) {
            anacleto += 0.02;
            felisberto += 0.03;
            anos++;
        }

        System.out.println("Anos necessários: " + anos);
    }
}