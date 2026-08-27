package exemplos;

public class ExemploLoop {
    public static void main(String[] args) {

        // Exemplo 1: Tabuada  do 8
        System.out.println("=== Tabuada do 8 ===");

        for (int i = 1; i <= 10; i++) {
            System.out.println("8 x" + i + " = " + (8 * i));
        }

        // Exemplo 2 : Contagem regressiva
        System.out.println("=== Contagem regressiva ===");
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        System.out.println("Let's Go");

    }
}
