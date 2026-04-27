package br.com.rpg.logica;

import br.com.rpg.entidades.*;
import br.com.rpg.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Jogo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Configuração do Jogador (Objetivo 4)
        System.out.print("Digite o nome do seu herói: ");
        String nomeHeroi = sc.nextLine();
        Jogador jogador = new Jogador(nomeHeroi);
        jogador.escolherEquipamento();

        // 2. Lista de Inimigos (Objetivo 6)
        List<Inimigo> horda = new ArrayList<>();
        horda.add(new Esqueleto());
        horda.add(new Sombra());
        horda.add(new Ogro());

        List<String> resultados = new ArrayList<>();
        boolean jornadaAtiva = true;

        // 3. Loop de Batalhas
        for (Inimigo inimigo : horda) {
            if (!jornadaAtiva) break;

            Batalha batalhaAtual = new Batalha(jogador, inimigo);
            jornadaAtiva = batalhaAtual.iniciar();

            if (jornadaAtiva) {
                resultados.add("Vitória contra " + inimigo.getNome());
                // Recupera vida total ao vencer (Regra Objetivo 6)
                jogador.setVida(1000);
                System.out.println("Vida recuperada para o próximo desafio!");
            } else {
                resultados.add("Derrota contra " + inimigo.getNome());
            }
        }

        // 4. Resultado Final
        System.out.println("\n======= RESUMO DA JORNADA =======");
        for (String res : resultados) {
            System.out.println("- " + res);
        }
    }
}