package br.com.etechoracio.colmeia.model;

public class Operaria extends Abelha implements ColetarRecursos, DefenderColmeia {
    public int horasVoo;

    @Override
    public double calcularConsumo() {
        return 10.0 + (horasVoo * 2.0);
    }

    @Override
    public void executarAtividade() {
        System.out.println("Atividade: Coletando néctar e cuidando das larvas.");
    }

    @Override
    public void coletarRecursos() {
        System.out.println("-> Coletando néctar nas flores.");
    }

    @Override
    public void defenderColmeia() {
        System.out.println("-> Defendendo a entrada da colmeia.");
    }
}