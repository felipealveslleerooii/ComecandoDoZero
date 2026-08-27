package modelo;

public class Main {
    public static void main(String[] args) {

        // Criando o Corola
        Carro carro1 = new Carro();
        carro1.modelo = "Corola";
        carro1.cor = "Prata";
        carro1.velocidadeMaxima = 250;
        carro1.ano = 2014;
        carro1.numPassageiros = 5;

        // Criando o jetta
        Carro carro2 = new Carro();
        carro2.modelo = "Jetta";
        carro2.cor = "Azul";
        carro2.velocidadeMaxima = 225;
        carro2.ano = 2023;
        carro2.numPassageiros = 5;


        // 1º: Mostra as informações fixas do carro primeiro
        System.out.println("=== INFORMAÇÕES DO CARRO ===");
        carro1.exibirDados();
        carro2.exibirDados();


        // 2º: Faz os testes de simulação depois
        System.out.println("\n=== TESTANDO OS CARROS ===");
        carro1.acelerar(50);
        carro1.acelerar(120);
        carro1.acelerar(100);

        System.out.println("-------------------------------------------------");


        carro1.frear(80);
        carro1.frear(200);

        System.out.println("-------------------------------------------------");

        carro2.acelerar(120);
        carro2.acelerar(100);
        carro2.acelerar(120);

        System.out.println("-------------------------------------------------");

        carro2.frear(80);
        carro2.frear(200);

        System.out.println("-------------------------------------------------");

    }
}
