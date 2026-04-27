package br.com.rpg.logica;

import br.com.rpg.model.Criatura;

public class Batalha {
    private Criatura jogador;
    private Criatura inimigo;
    private String vencedor;

    public Batalha(Criatura jogador, Criatura inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
    }

    public boolean iniciar() {
        System.out.println("\n--- INÍCIO DA BATALHA: " + jogador.getNome() + " VS " + inimigo.getNome() + " ---");
        jogador.fraseDeApresentacao();
        inimigo.fraseDeApresentacao();

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            System.out.println("\n--- Turno do Jogador ---");
            jogador.fazAtaque(inimigo);

            if (inimigo.estaVivo()) {
                System.out.println("\n--- Turno do Inimigo ---");
                inimigo.fazAtaque(jogador);
            }

            jogador.mostraVida();
            inimigo.mostraVida();
        }

        if (jogador.estaVivo()) {
            this.vencedor = jogador.getNome();
            inimigo.fraseDeMorte();
            System.out.println("\nVITÓRIA: " + vencedor + " venceu a batalha!");
            return true;
        } else {
            this.vencedor = inimigo.getNome();
            jogador.fraseDeMorte();
            System.out.println("\nDERROTA: " + vencedor + " eliminou você.");
            return false;
        }
    }

    public String getVencedor() {
        return vencedor;
    }
}