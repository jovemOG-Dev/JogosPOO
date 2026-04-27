# RPG Java - Sistema de Batalha de Console

Este projeto é um simulador de batalhas de RPG baseado em turnos, desenvolvido como parte dos estudos da disciplina de **Programação Orientada a Objetos (POO)**. O objetivo principal é aplicar conceitos fundamentais de POO em um cenário prático e interativo.

## Conceitos de POO Aplicados
O sistema foi estruturado para demonstrar o uso de:
* **Classes Abstratas:** Utilizadas como base para `Criatura`, `Inimigo` e `Arma`, definindo comportamentos obrigatórios para as subclasses.
* **Herança:** Implementada em diversos níveis, desde tipos de criaturas até especializações de itens de defesa e armas.
* **Polimorfismo:** Demonstrado na sobrescrita de métodos como `fazAtaque()` e `danoReduzido()`, permitindo comportamentos únicos para diferentes inimigos e tipos de defesa.
* **Encapsulamento:** Proteção de atributos sensíveis (vida, dano, chance) com o uso de modificadores de acesso e métodos acessores.

##  Funcionalidades Implementadas
* **Sistema de Munição:** Armas de longa distância (Arco e Pistola) possuem limite de uso, exigindo estratégia do jogador.
* **Defesa Híbrida:** Inimigos avançados podem utilizar mecânicas combinadas de bloqueio de dano fixo e chance de esquiva.
* **Progressão de Batalhas:** O jogador enfrenta uma sequência de 3 inimigos distintos, recuperando sua energia após cada vitória.
* **Customização Inicial:** Escolha do nome do herói e seleção de um arsenal composto por uma arma de curta distância e uma de longa distância.

## Estrutura do Projeto
O código está organizado em packages para melhor manutenibilidade:
- `br.com.rpg.model`: Abstrações e contratos base.
- `br.com.rpg.entidades`: Implementações de Jogador e Inimigos.
- `br.com.rpg.itens`: Armas e equipamentos de defesa.
- `br.com.rpg.logica`: Motores de jogo e gerenciamento de batalha.

##  Como Executar
1. Certifique-se de ter o **JDK 17+** instalado.
2. Clone o repositório.
3. Compile e execute a classe `Jogo.java` localizada no package `br.com.rpg.logica`.