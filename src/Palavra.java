import java.util.Arrays;
import java.util.List;

public class Palavra {
    // Lista de palavras possíveis
    private final List<String> palavras = Arrays.asList("bolo", "manga", "alho", "caju", "mel", "oleo", "arroz", "leite", "suco", "peixe", "mingau", "alface", "cenoura", "abacate", "chuchu");

    private String palavraSecreta;// Palavra secreta a ser adivinhada/armazenada
    private String palavraComChute;// Palavra com os chutes do jogador

    public void gerarPalavraSecreta(){
        // Nós vamos gerar uma palavra secreta aleatória do 0 ao 6, já que são 7 palavras;
        var range = this.palavras.size() - 1;//tamanho da lista;
        var index = (int) (Math.random() * range);//gerando um double/número aleatório; Math é uma classe que fornece métodos para operações matemáticas;

        this.palavraSecreta = this.palavras.get(index);// Palavra secreta a ser adivinhada;
        this.palavraComChute = "_".repeat(this.palavraSecreta.length());
        //Ele repete a quantidade de letras que aquela palavra irá ter.
    }

    //Precisamos revelar essa letra aos poucos:
    public void revelarLetra(String letra){
        //Vamos usar uma estrutura de looping, o for;
        for (int i = 0; i < this.palavraSecreta.length(); i++){
            if (this.palavraSecreta.charAt(i) == letra.charAt(0)){
                this.palavraComChute = this.palavraComChute.substring(0, i) + letra + this.palavraComChute.substring(i + 1);
                // Resumindo o que ocorreu aqui: estamos revelando a letra correta na palavra com chute. Usando o substring para substituir a letra na posição correta e usando o i++ para avançar para a próxima letra, sempre começando pelo 0.
                //charAt é um método que retorna o caractere em uma posição específica.
            }
        }
    }

    public boolean palavraCompleta(){
        return !this.palavraComChute.contains("_");
        // Se não contém mais "_" significa que a palavra foi completa, retornando se a palavra é verdadeira ou falsa, se ela ainda contém algum hífen, ou não.
    }

    public List<String> getPalavras(){
        return palavras;// Lista de palavras possíveis;
    }

    public String getPalavraSecreta(){
        return palavraSecreta;// Palavra secreta a ser adivinhada;
    }

    // Palavra com os chutes do jogador;
    public String getPalavraComChute(){
        return palavraComChute;
    }

    public void setPalavraComChute(String palavraComChute){
        this.palavraComChute = palavraComChute;
    }
}
