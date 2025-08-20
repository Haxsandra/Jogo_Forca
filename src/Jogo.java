import java.util.ArrayList;
import java.util.Scanner;

public class Jogo {
    // Atributos do jogo - palavra e jogador;
    private final Palavra palavra;
    private final Jogador jogador;

    // Construtor do jogo - sempre que um novo jogo for criado, eu vou precisar passar para ele a nossa "palavra" e o nosso "jogador".
    public Jogo(Palavra palavra, Jogador jogador){
        this.palavra = palavra;
        this.jogador = jogador;
    }
    // Método para iniciar o jogo;
    public void iniciarJogo(){
        var numeroChutes = 8;// Número máximo de chutes;
        var chutes = new ArrayList<String>();// Lista para armazenar os chutes do jogador;

        this.palavra.gerarPalavraSecreta();// Gera a palavra secreta;

        var scanner = new Scanner (System.in /* Scanner para ler a entrada do jogador e inserir algo */);

        System.out.println("Olá " + this.jogador.getNome() + ", bem-vindo ao Jogo da Forca!");
        System.out.println("Você tem " + numeroChutes + " chutes para adivinhar a palavra secreta.");
        System.out.println("Uma dica: a palavra secreta tem o tema COMIDA.");
        System.out.println(this.palavra.getPalavraComChute() + "\n");

        // Loop principal do jogo, ou seja, enquanto a palavra NÃO estiver completa continue;
        while (!this.palavra.palavraCompleta() && chutes.size() < numeroChutes){
            System.out.println("Digite seu chute: ");
            var chute = scanner.nextLine();// Lê o chute do jogador;

            // Verifica se o chute já foi dado 
            if (chutes.contains(chute)){
                System.out.println("Você já chutou essa letra, tente novamente!");
                continue; // Pula para a próxima iteração do loop, ele continua após avisar que a letra já foi chutada;
            }
            chutes.add(chute);// Adiciona o chute à lista de chutes;

            this.palavra.revelarLetra(chute);// Revela a letra na palavra com chute, para saber se tem essa letra dentro da nossa palavra secreta;

            System.out.println("Palavra: " + this.palavra.getPalavraComChute());// Mostra a palavra com os chutes do jogador;


            //Agora nós vamos verificar se a palavra já foi completa, com o seguinte if;
            if (this.palavra.palavraCompleta()){
                System.out.println("Parabéns " + this.jogador.getNome() + ", você adivinhou a palavra secreta!");
            }else if(chutes.size() == numeroChutes){
                System.out.println("Poxa " + this.jogador.getNome() + ", você perdeu! A palavra secreta era " + this.palavra.getPalavraSecreta());
            }
        }
    }
}