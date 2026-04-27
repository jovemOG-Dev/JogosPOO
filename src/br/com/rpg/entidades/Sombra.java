package br.com.rpg.entidades;

import br.com.rpg.itens.DefesaHibrida;

public class Sombra extends Inimigo {
    public Sombra() {
        // Nome, Vida, Ataque, Defesa Híbrida (15 bloqueio, 25% esquiva)
        super("Sombra Voraz", 400, 80, new DefesaHibrida(15, 25));
    }

    @Override
    public void fraseDeApresentacao() {
        System.out.println("Você não pode acertar o que não vê...");
    }

    @Override
    public void fraseDeMorte() {
        System.out.println("Dissipando na escuridão...");
    }
}