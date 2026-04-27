package br.com.rpg.entidades;

import java.util.Random;
import br.com.rpg.model.Criatura;

public class Ogro extends Inimigo {
    public Ogro() {
        super("Ogro Esmagador", 800, 120);
    }

    @Override
    public void fazAtaque(Criatura criaturaAtacada) {
        Random rd = new Random();
        // Dano variável: entre 80% e 120% do ataque base
        int variacao = rd.nextInt(40) - 20;
        int danoFinal = 120 + variacao;

        System.out.println("Jogador desfiriu um golpe pesado!");
        criaturaAtacada.tomaDano(danoFinal);
    }

    @Override
    public void fraseDeApresentacao() { System.out.println("OGRO ESMAGA!"); }
    @Override
    public void fraseDeMorte() { System.out.println("Ouro... meu... ouro..."); }
}