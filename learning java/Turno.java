
// o import traz uma ferramenta pronta do java para dentro do programa. aqui trouxe o Scanner, que serve para ler o que o usuário digita no teclado (funciona como o "leia" do Portugol)
import java.util.Scanner;

// o nome da classe. é o nome do programa, e tem que ser igual ao nome do arquivo
public class Turno {

    // o main é o ponto de partida, é onde o java começa a executar. funciona como o
    // "inicio" do Portugol
    public static void main(String[] args) {
        // cria o objeto Scanner chamado "ler". o System.in diz que a leitura vem do
        // teclado. a partir daqui, é com o "ler" que a gente pega o que o usuário
        // digita
        Scanner ler = new Scanner(System.in);
        // exibe o texto que está dentro das aspas e pula uma linha no final. funciona
        // como o escreval, serve para avisar o usuário o que ele precisa digitar
        System.out.println("Digite o turno desejado(M-T-N): ");
        // cria a variável turno do tipo String (texto) e guarda nela o que o usuário
        // digitou. o nextLine() lê a linha inteira até o usuário apertar enter, igual o
        // "leia" do Portugol
        String turno = ler.nextLine();

        // o if é o "se" do Portugol. ele só executa o bloco se a condição dentro dos
        // parênteses for verdadeira. o equalsIgnoreCase compara strings sem diferenciar
        // maiúscula de minúscula, então "m" e "M" funcionam igual
        if (turno.equalsIgnoreCase("M")) {
            // exibe a palavra Bom dia! na tela. como está entre aspas, mostra exatamente o
            // texto
            System.out.println("Bom dia!");

            // o else if é o "senao se" do Portugol. só é testado se o if de cima for falso,
            // e funciona da mesma forma: executa o bloco se a condição for verdadeira. aqui
            // testa se o turno é T (tarde)
        } else if (turno.equalsIgnoreCase("T")) {

            // exibe a palavra Boa tarde! na tela
            System.out.println("Boa tarde!");

            // outro else if, só é testado se o if e o else if de cima foram falsos. aqui
            // testa se o turno é N (noite)
        } else if (turno.equalsIgnoreCase("N")) {

            // exibe a palavra Boa Noite! na tela
            System.out.println("Boa Noite!");

            // o else é o "senao" do Portugol. ele não tem condição, executa quando todas as
            // de cima foram falsas, ou seja, quando o usuário digitou qualquer coisa
            // diferente de M, T ou N
        } else {

            // exibe a mensagem de erro quando o turno não é nenhum dos três
            System.out.println("Turno inexistente!");

        }

    }

}