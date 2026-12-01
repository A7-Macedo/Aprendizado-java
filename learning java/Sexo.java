
// o import traz uma ferramenta pronta do java para dentro do programa. aqui trouxe o Scanner, que serve para ler o que o usuário digita no teclado (funciona como o "leia" do Portugol)
import java.util.Scanner;

// o nome da classe. é o nome do programa, e tem que ser igual ao nome do arquivo
public class Sexo {

    // o main é o ponto de partida, é onde o java começa a executar. funciona como o
    // "inicio" do Portugol
    public static void main(String[] args) {
        // cria o objeto Scanner chamado "ler". o System.in diz que a leitura vem do
        // teclado. a partir daqui, é com o "ler" que a gente pega o que o usuário
        // digita
        Scanner ler = new Scanner(System.in);
        // exibe o texto que está dentro das aspas e pula uma linha no final. funciona
        // como o escreval, serve para avisar o usuário o que ele precisa digitar
        System.out.println("Digite seu sexo(F-M): ");
        // cria a variável Resposta do tipo String (texto) e guarda nela o que o usuário
        // digitou. o nextLine() lê a linha inteira até o usuário apertar enter, igual o
        // "leia" do Portugol
        String Resposta = ler.nextLine();

        // o if é o "se" do Portugol. ele só executa o bloco se a condição dentro dos
        // parênteses for verdadeira
        if (Resposta.equalsIgnoreCase("M")) {
            // o equals tem uma ideia de equivalência e vai ser usado em comparação de
            // strings(caracteres). já o equalsIgnoreCase, independente do caractere, ele lê
            // igual, ou seja, caso for maiúsculo ou minúsculo ele lê igual. por isso "m" e
            // "M" funcionam. em string não se usa o "==" para comparar, o certo é o equals
            // exibe a palavra Masculino! na tela. como está entre aspas, mostra exatamente
            // o texto
            System.out.println("Masculino!");

            // o else if é o "senao se" do Portugol. só é testado se o if de cima for falso,
            // e funciona da mesma forma: executa o bloco se a condição for verdadeira
        } else if (Resposta.equalsIgnoreCase("F")) {

            // exibe a palavra Feminino! na tela
            System.out.println("Feminino!");

            // o else é o "senao" do Portugol. ele não tem condição, executa quando todas as
            // de cima foram falsas, ou seja, quando o usuário digitou qualquer coisa
            // diferente de M ou F
        } else {

            // exibe a mensagem de erro quando a resposta não é nem M nem F
            System.out.println("Sexo inexistente!");

        }

    }

}