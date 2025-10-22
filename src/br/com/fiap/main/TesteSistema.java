package br.com.fiap.main;

import br.com.fiap.entities.Cliente;
import br.com.fiap.entities.Endereco;
import jdk.dynalink.beans.StaticClass;

import javax.swing.*;

public class TesteSistema {

    // String
    static String texto(String j){
        return JOptionPane.showInputDialog(j);
    }
    static int inteiro(String j){
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }
    static double real(String j){
        return  Double.parseDouble(texto(j));
    }

    public static void main(String[] args) {

        // String nome, int idade, double altura
        Cliente objetoCliente = new Cliente(
                texto("Nome: "),
                inteiro("Idade: "),
                real("Altura: ")
        );
        // String logradouro, int numero, String complemento, String bairro, String cidade
        Endereco objetoEndereco = new Endereco(
                texto("Logradouro: "),
                inteiro("Número: "),
                texto("Complemento: "),
                texto("Bairro: "),
                texto("Cidade: ")
        );

        objetoCliente.setEndereco(objetoEndereco);

        // Saídas
        System.out.println(objetoCliente);


    }

}

