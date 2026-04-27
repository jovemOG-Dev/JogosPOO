package br.com.rpg.entidades;

import br.com.rpg.model.Arma;
import br.com.rpg.itens.*;
import br.com.rpg.model.Criatura;

import java.util.Scanner;

public class Jogador extends Criatura {
    private Arma[] armas;

    public Jogador(String nome) {
        super(nome, 1000);
        this.armas = new Arma[2]; // Espaço para 1 curta e 1 longa
    }

    // Configuração inicial de armas (Objetivo 4)
    public void escolherEquipamento() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- Seleção de Equipamento ---");

        // Seleção de Arma de Curta Distância
        System.out.println("Escolha sua arma de CURTA distância:");
        System.out.println("1) Espada | 2) Machado | 3) Faca");
        System.out.print("----" + "\n➢Selecione: ");
        int curta = sc.nextInt();
        this.armas[0] = (curta == 1) ? new Espada() : (curta == 2) ? new Machado() : new Faca();

        // Seleção de Arma de Longa Distância
        System.out.println("\nEscolha sua arma de LONGA distância (com munição):");
        System.out.println("1) Pistola | 2) Arco e Flecha | 3) Metralhadora");
        System.out.print("----" + "\n➢Selecione: ");
        int longa = sc.nextInt();
        this.armas[1] = (longa == 1) ? new Pistola() : (longa == 2) ? new ArcoEFlecha() : new Metralhadora();

        System.out.println("\nEquipamento pronto! Boa sorte, " + getNome() + ".");
    }

    @Override
    public void fazAtaque(Criatura criaturaAtacada) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nSua vez! Escolha o ataque:");
        for (int i = 0; i < armas.length; i++) {
            System.out.print((i + 1) + ") ");
            armas[i].descricao();
        }

        System.out.print("----" + "\n➢Selecione: ");
        int escolha = sc.nextInt();
        while (escolha < 1 || escolha > armas.length) {
            System.out.print("Escolha inválida. Tente novamente: ");
            escolha = sc.nextInt();
        }
        armas[escolha - 1].acao(criaturaAtacada);
    }

    @Override public void fraseDeApresentacao() { System.out.println("Pelo Corinthians!"); }
    @Override public void fraseDeMorte() { System.out.println("Fiel... Até o fim..."); }
}