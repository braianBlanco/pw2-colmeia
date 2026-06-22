package br.com.etechoracio.colmeia.model;

public class Zangao extends Abelha implements DefenderColmeia {
    public int voosAcasalamento;

    @Override
    public double calcularConsumo() {
        return 15.0 + (voosAcasalamento * 3.0);
    }

    @Override
    public void executarAtividade() {
        System.out.println("Atividade: Realizando voos de acasalamento.");
    }

    @Override
    public void defenderColmeia() {
        System.out.println("-> Defendendo a entrada da colmeia.");
    }
}