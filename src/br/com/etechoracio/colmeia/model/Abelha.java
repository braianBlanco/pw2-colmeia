package br.com.etechoracio.colmeia.model;

public abstract class Abelha {
    public String nome;
    public int idadeDias;

    public void exibir() {
        System.out.println("--------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idadeDias + " dias");
        System.out.println("Consumo Diário: " + calcularConsumo() + " mg");
        executarAtividade();
    }

    public abstract double calcularConsumo();
    public abstract void executarAtividade();
}