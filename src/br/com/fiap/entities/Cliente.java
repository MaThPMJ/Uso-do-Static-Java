package br.com.fiap.entities;

public class Cliente {

    // visibilidade, tipo de dados e atributos
    private String nome;
    private int idade;
    private double altura;
    private Endereco endereco;

    public Cliente() {
    }

    public Cliente(String nome, int idade, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
    }

    // metodos setters (entradas)
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    // metodos getters (retornar \ exibir )
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getAltura() {
        return altura;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    @Override
    public String toString() {
        return "Cliente" +
                "\nNome: " + nome +
                "\nIdade: " + idade +
                "\nAltura: " + altura +
                "\nEndereco: " + endereco;
    }
}
