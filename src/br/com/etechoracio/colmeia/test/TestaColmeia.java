package br.com.etechoracio.colmeia.test;

import br.com.etechoracio.colmeia.model.*;

public class TestaColmeia {
    public static void main(String[] args) {

        System.out.println("============= TESTANDO CAPACIDADES ESPECIAIS =====================");

        System.out.println("===============================================");
        Operaria flora = new Operaria();
        flora.nome = "Flora";
        System.out.println("\nAbelha: " + flora.nome);
        flora.coletarRecursos();
        flora.defenderColmeia();
        System.out.println("===============================================");

        System.out.println("===============================================");
        Zangao zeca = new Zangao();
        zeca.nome = "Zeca";
        System.out.println("\nAbelha: " + zeca.nome);
        zeca.defenderColmeia();
        System.out.println("===============================================");

        System.out.println("===============================================");
        Rainha aurora = new Rainha();
        aurora.nome = "Aurora";
        System.out.println("\nAbelha: " + aurora.nome);
        System.out.println("Não possui capacidades especiais.");
        System.out.println("=================================================");
    }
}