public class Jogo {
    public static void main(String[] args){
        
        Criatura jogador = new Jogador("Chapolin Colorado");
        Criatura inimigo = new Demonion();

        System.out.println("A BATALHA");
        System.out.println("################\n");
        jogador.fraseDeApresentacao();
        inimigo.fraseDeApresentacao();

        while (true) { 
            
            System.out.println("Vez do Jogador: ");
            jogador.fazAtaque(inimigo);

            if( inimigo.estaVivo() ){
                System.out.println("Vez do Inimigo: ");
                inimigo.fazAtaque(jogador);
            }

            if( !jogador.estaVivo() ){
                jogador.fraseDeMorte();
                System.out.println("Inimigo Venceu");
                break;
            } else if ( !inimigo.estaVivo() ){
                inimigo.fraseDeMorte();
                System.out.println("Jogador Venceu");
                break;
            } else {
                jogador.mostraVida();
                inimigo.mostraVida();
            }

        }

    }
}

