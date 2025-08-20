public class Main {
    public static void main(String [] args){
        // Criação dos objetos necessários para o jogo (Jogador, Palavra e Jogo);
        var jogador = new Jogador("Jogador1");
        var palavra = new Palavra();
        var jogo = new Jogo(palavra, jogador);

        jogo.iniciarJogo();
    }
}
