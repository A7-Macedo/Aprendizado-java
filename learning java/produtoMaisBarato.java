
// o import traz uma ferramenta pronta do java para dentro do programa. aqui trouxe o Scanner, que serve para ler o que o usuário digita no teclado (funciona como o "leia" do Portugol)
import java.util.Scanner;

// o nome da classe. é o nome do programa, e tem que ser igual ao nome do arquivo
public class produtoMaisBarato {

    // o main é o ponto de partida, é onde o java começa a executar. funciona como o
    // "inicio" do Portugol
    public static void main(String[] args) {
        // cria o objeto Scanner chamado "ler". o System.in diz que a leitura vem do
        // teclado. a partir daqui, é com o "ler" que a gente pega o que o usuário
        // digita
        Scanner ler = new Scanner(System.in);
        // exibe o texto que está dentro das aspas e pula uma linha no final. funciona
        // como o escreval, serve para avisar o usuário o que ele precisa digitar
        System.out.println("Qual é o preço do primeiro produto: ");
        // cria a variável v1 do tipo double (número com casas decimais, igual o "real"
        // do Portugol) e guarda nela o preço digitado. o nextDouble() lê um número
        // decimal, igual o "leia" do Portugol
        double v1 = ler.nextDouble();
        // exibe o texto pedindo o preço do segundo produto
        System.out.println("Qual é o preço do segundo: ");
        // cria a variável v2 do tipo double e guarda o preço do segundo produto, da
        // mesma forma que o v1
        double v2 = ler.nextDouble();
        // o if é o "se" do Portugol. ele só executa o bloco se a condição dentro dos
        // parênteses for verdadeira. o ">" significa maior que, ou seja, se o preço do
        // primeiro for maior que o do segundo, o segundo é o mais barato
        if (v1 > v2) {

            // exibe a mensagem do primeiro produto como o mais barato
            System.out.println("O produto primeiro é mais barato!");

            // o else if é o "senao se" do Portugol. só é testado se o if de cima for falso.
            // aqui testa se o preço do segundo é maior que o do primeiro
        } else if (v2 > v1) {

            // exibe a mensagem do segundo produto como o mais barato
            System.out.println("O segundo produto é mais barato!");

            // o else é o "senao" do Portugol. ele não tem condição, executa quando todas as
            // de cima foram falsas, ou seja, quando nenhum é maior que o outro e os dois
            // preços são iguais
        } else {

            // exibe a mensagem avisando que os dois têm o mesmo preço
            System.out.println("Os dois tem o mesmo preço!");

        }
    }

}