package br.com.cinema.model;

public class Ingresso {

    private String tipo;   // "INTEIRO" ou "MEIA"
    private double preco;

    public Ingresso() {
    }

    public Ingresso(String tipo, double preco) {
        this.tipo = tipo;
        this.preco = preco;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}