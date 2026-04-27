package br.com.rpg.logica;

import br.com.rpg.model.Criatura;

import java.util.Scanner;

public class Batalha {
    private Criatura jogador;
    private Criatura inimigo;
    private String vencedor;

    public Batalha(Criatura jogador, Criatura inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
    }

    public boolean iniciar() {
        Scanner sc = new Scanner(System.in); // Scanner para capturar a pausa
        System.out.println("\n--- INÍCIO DA BATALHA: " + jogador.getNome() + " VS " + inimigo.getNome() + " ---");
        jogador.fraseDeApresentacao();
        inimigo.fraseDeApresentacao();

        int turno = 1;

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            System.out.println("\n===================================");
            System.out.println("            TURNO " + turno);
            System.out.println("===================================");

            System.out.println("\n--- Turno do Jogador ---");
            jogador.fazAtaque(inimigo);

            if (inimigo.estaVivo()) {
                System.out.println("\n--- Turno do Inimigo ---");
                inimigo.fazAtaque(jogador);
            }

            System.out.println("\n--- RESUMO DO TURNO ---");
            jogador.mostraVida();
            inimigo.mostraVida();

            // Lógica de pausa para leitura (conforme solicitado)
            System.out.print("\n➢ Pressione ENTER para continuar...");
            sc.nextLine();

            turno++;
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