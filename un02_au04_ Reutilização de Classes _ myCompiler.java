import java.util.*;
import java.lang.*;
import java.io.*;

// Classe Veiculo
class Veiculo {
    protected String marca;
    protected String modelo;
    protected int ano;

    // Construtor
    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    // Método para exibir detalhes
    public void exibirDetalhes() {
        System.out.println("Marca:" + marca);
        System.out.println("Modelo:" + modelo);
        System.out.println("ano:" + ano);
    }
}
// subclasse Carro
class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String marca, String modelo, int ano, int numeroPortas) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
    }
    
    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Numero de Portas:" + numeroPortas);
        System.out.println("---------------------");
    }
}

// subclasse Moto
class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String marca, String modelo, int ano, int cilindradas){
        super(marca, modelo, ano);
        this.cilindradas = cilindradas;
    }
    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Cilindradas:" + cilindradas + "cc");
        System.out.println("---------------------");
    }
}

// Classe Principal
public class Main {
    public static void main(String[] args) {
        // Criando Objetos
        Carro meuCarro = new Carro("Toyota", "Corolla", 2024, 4);
        Moto minhaMoto = new Moto("Honda", "CG 160", 2020, 160);

        // Exibindo Detalhes
        System.out.println("=== DETALHES DO CARRO ===");
        meuCarro.exibirDetalhes();

        System.out.println("=== DETALHE DA MOTO ===");
        minhaMoto.exibirDetalhes();
    }
}