package br.com.rpg.model;

import java.util.Random;

public abstract class Arma {
    private String nome;
    private int dano;
    private int chance;
    private int municao;
    private boolean usaMunicao;

    public Arma(String nome, int dano, int chance) {
        this.nome = nome;
        this.dano = dano;
        this.chance = chance;
        this.usaMunicao = false; // Para armas brancas
    }

    // Sobrecarga de construtor para armas com munição
    public Arma(String nome, int dano, int chance, int municao) {
        this(nome, dano, chance);
        this.municao = municao;
        this.usaMunicao = true;
    }

    public void descricao() {
        String infoMunicao = usaMunicao ? " | Munição: " + municao : "";
        System.out.println(this.nome +
                " - dano: " + this.dano +
                " - chance: " + this.chance + "%" + infoMunicao);
    }

    public void acao(Criatura c) {
        // Regra de Munição (Objetivo 3)
        if (usaMunicao && municao <= 0) {
            System.out.println("Sem munição para " + nome + "! Dano causado: 0");
            return;
        }

        Random rd = new Random();
        int sorteio = rd.nextInt(100);

        if (sorteio < chance) {
            if (usaMunicao) municao--; // Gasta munição ao atacar
            c.tomaDano(this.dano);
        } else {
            if (usaMunicao) municao--; // Gasta mesmo se errar o alvo
            System.out.println("Ataque com " + nome + " falhou.");
        }
    }
}