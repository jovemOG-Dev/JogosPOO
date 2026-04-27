package br.com.rpg.itens;

import br.com.rpg.model.Defesa;

public class Escudo extends Defesa {
    private int reducao;

    public Escudo( int reducao ){
        this.reducao = reducao;
    }

    @Override
    public int danoReduzido( int danoOriginal ){
        if( reducao > danoOriginal ){
            return 0;
        }
        return danoOriginal - reducao;
    }
}
