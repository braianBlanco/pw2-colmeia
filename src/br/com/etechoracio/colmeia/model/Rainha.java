package br.com.etechoracio.colmeia.model;

public class Rainha extends Abelha {
    public int ovosPorDia;

    @Override
    public double calcularConsumo() {
        return 20.0 + (ovosPorDia * 0.01);
    }

    @Override
    public void executarAtividade() {
        System.out.println("Atividade: Reprodução da colônia (Colocando ovos).");
    }
}