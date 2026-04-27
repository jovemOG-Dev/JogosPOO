package br.com.rpg.itens;

import br.com.rpg.model.Defesa;
import java.util.Random;

public class DefesaHibrida extends Defesa {
    private int reducaoDano;
    private int chanceEsquiva;

    public DefesaHibrida(int reducaoDano, int chanceEsquiva) {
        this.reducaoDano = reducaoDano;
        this.chanceEsquiva = chanceEsquiva;
    }

    @Override
    public int danoReduzido(int danoOriginal) {
        Random rd = new Random();
        // Lógica de Esquiva
        if (rd.nextInt(100) < chanceEsquiva) {
            System.out.println("Esquivou completamente do ataque!");
            return 0;
        }
        // Lógica de Bloqueio (Escudo)
        if (reducaoDano > danoOriginal) {
            return 0;
        }
        return danoOriginal - reducaoDano;
    }
}