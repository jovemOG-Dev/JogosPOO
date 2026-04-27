package br.com.rpg.entidades;

import br.com.rpg.itens.Escudo;

public class Demonion extends Inimigo {
    public Demonion() {
        super("Demonion", 500, 200, new Escudo(10) );
    }

    @Override
    public void fraseDeApresentacao() {
        System.out.println("Eu sou o Demonion!");
    }

    @Override
    public void fraseDeMorte() {
        System.out.printf("Eu voltarei.");
    }
}
