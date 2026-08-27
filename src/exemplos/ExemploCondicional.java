package exemplos;

public class ExemploCondicional {
    public static void main(String[] args) {

        double saldo = 100;
        double valorSaque = 230;

        if (saldo >= valorSaque) {
            System.out.println("Saque autorizado! Novo saldo: " + (saldo - valorSaque));
        } else  {
            System.out.println("Saldo insuficiente! Saque negado: " + saldo);
        }
    }
}
