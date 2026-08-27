package modelo;

public class Carro {

    public String modelo;
    public String cor;
    public int numPassageiros;
    public double velocidadeMaxima;
    public double velocidadeAtual;
    public int ano;

    public Carro(String modelo, String cor, int numPassageiros) {
        this.modelo = modelo;
        this.cor = cor;
        this.numPassageiros = numPassageiros;
        this.velocidadeMaxima = 0;
        this.velocidadeAtual = 0; // O carro sempre começa parado (0 km/h)
    }
    public Carro() {
    }

    // MÉTODO PARA ACELERAR
    public void acelerar(double quantidade) {
        if (this.velocidadeAtual + quantidade <= this.velocidadeMaxima) {
            this.velocidadeAtual += quantidade;
            System.out.println(this.modelo + " acelerou para " + this.velocidadeAtual + " km/h.");
        } else {
            this.velocidadeAtual = this.velocidadeMaxima;
            System.out.println(this.modelo + " atingiu a VELOCIDADE MÁXIMA de " + this.velocidadeMaxima + " km/h!");
        }
    }

    // MÉTODO PARA FREAR
    public void frear(double quantidade) {
        if (this.velocidadeAtual - quantidade >= 0) {
            this.velocidadeAtual -= quantidade;
            System.out.println(this.modelo + " freou para " + this.velocidadeAtual + " km/h.");
        } else {
            this.velocidadeAtual = 0;
            System.out.println(this.modelo + " parou completamente (0 km/h).");
        }
    }

    public void exibirDados() {
        System.out.println("--------------------------------");
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Cor: " + this.cor);
        System.out.println("Ano: " + this.ano);
        System.out.println("Passageiros: " + this.numPassageiros);
        System.out.println("Velocidade Atual: " + this.velocidadeAtual + " km/h");
        System.out.println("Velocidade Máxima: " + this.velocidadeMaxima + " km/h");
    }
}
