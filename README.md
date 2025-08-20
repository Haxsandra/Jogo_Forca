# 🎮Jogo da Forca – Java 21

Este é um projeto simples desenvolvido em Java 21 no Visual Studio Code, que recria o clássico Jogo da Forca com o tema Comida. Ele foi criado com o objetivo de acompanhar e demonstrar meu progresso nos estudos de programação ao longo do tempo.

### 📌 Sobre o Projeto

O jogo escolhe aleatoriamente uma palavra secreta de um conjunto pré-definido de palavras relacionadas a comida, e o jogador deve adivinhar a palavra dentro de 8 tentativas.

**A interface do jogo é exibida no terminal:**

Olá Jogador1, bem-vindo ao Jogo da Forca!

Você tem 8 chutes para adivinhar a palavra secreta.

Uma dica: a palavra secreta tem o tema COMIDA.

( _ _ _ _ )

Digite seu chute:

### 📖 Palavras Disponíveis

O jogo sorteia aleatoriamente entre as seguintes palavras:

bolo,
manga,
alho,
caju,
mel,
oleo,
arroz,
leite,
suco,
peixe,
mingau,
alface,
cenoura,
abacate,
chuchu;

### 🛠 Estrutura do Projeto
JOGO_FORCAJAVA/

├── bin/   -> arquivos compilados (.class)

├── src/   -> código fonte (.java)

└── README.md


src/: contém os arquivos .java do jogo.

bin/: contém os arquivos compilados após a execução.

### ▶️ Como Executar
Pré-requisitos
 - Ter o Java 21 instalado
- Ter o VSCode (ou outro editor) configurado com o Java Extension Pack

### Passos

- Clone o repositório ou copie os arquivos do projeto.
- Abra a pasta do projeto no VSCode.
- Compile os arquivos Java:
- javac -d bin src/*.java

Execute o jogo:

java -cp bin NomeDaClassePrincipal 

(Substitua NomeDaClassePrincipal pelo nome do seu arquivo principal com o método main).

### 🚀 Tecnologias Utilizadas

Java 21
/ Visual Studio Code

### ✨ Funcionalidades

- Sorteio aleatório de palavras do tema comida;
- Exibição da palavra oculta com underscores (_);
- Controle de tentativas (8 chances);
- Validação de chute do jogador;
- Mensagens dinâmicas de vitória ou derrota.

/*Esse projeto foi desenvolvido como parte do meu aprendizado em programação Java e é uma demonstração das minhas habilidades em lógica de programação, estrutura de dados e orientação a objetos. Foi feito com a ajuda de plataformas como youtube e documentação oficial do Java.*/