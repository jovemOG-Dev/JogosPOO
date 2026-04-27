package br.com.rpg.entidades;

public class Esqueleto extends Inimigo {
    public Esqueleto() {
        super("Esqueleto Guerreiro", 300, 45);
    }

    @Override
    public void fraseDeApresentacao() { System.out.println("*Sons de ossos batendo*"); }
    @Override
    public void fraseDeMorte() { System.out.println("*Desmorona em uma pilha de ossos*"); }
}