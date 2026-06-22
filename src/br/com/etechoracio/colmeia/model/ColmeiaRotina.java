package br.com.etechoracio.colmeia.model;

import java.util.ArrayList;
import java.util.List;

public class ColmeiaRotina {

    private List<Abelha> habitantes = new ArrayList<>();

    public void adicionarAbelha(Abelha abelha) {
        habitantes.add(abelha);
    }

    public void rodarRotinaDiaria() {
        double consumoTotalColmeia = 0;

        System.out.println("=== INICIANDO ROTINA DIÁRIA DA COLMEIA ===");

        for (Abelha abelha : habitantes) {
            abelha.exibir();
            consumoTotalColmeia += abelha.calcularConsumo();
        }

        System.out.println("=========================================");
        System.out.println("CONSUMO TOTAL DA COLMEIA: " + consumoTotalColmeia + " mg");
        System.out.println("=========================================");
    }
}