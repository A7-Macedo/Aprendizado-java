
// o import traz uma ferramenta pronta do java para dentro do programa. aqui trouxe o Scanner, que serve para ler o que o usuário digita no teclado (funciona como o "leia" do Portugol)
import java.util.Scanner;

// o nome da classe. é o nome do programa, e tem que ser igual ao nome do arquivo
public class situacaoAluno {

    // o main é o ponto de partida, é onde o java começa a executar. funciona como o
    // "inicio" do Portugol
    public static void main(String[] args) {
        // cria o objeto Scanner chamado "ler". o System.in diz que a leitura vem do
        // teclado. a partir daqui, é com o "ler" que a gente pega o que o usuário
        // digita
        Scanner ler = new Scanner(System.in);
        // exibe o texto que está dentro das aspas e pula uma linha no final. funciona
        // como o escreval, serve para avisar o usuário o que ele precisa digitar
        System.out.println("Digite a primeira nota do aluno: ");
        // cria a variável n1 do tipo double (número com casas decimais, igual o "real"
        // do Portugol) e guarda nela a nota digitada. o nextDouble() lê um número
        // decimal, igual o "leia" do Portugol
        double n1 = ler.nextDouble();
        // exibe o texto pedindo a segunda nota
        System.out.println("Digite a segunda nota do aluno: ");
        // cria a variável n2 do tipo double e guarda a segunda nota digitada, da mesma
        // forma que o n1
        double n2 = ler.nextDouble();
        // calcula a média somando as duas notas e dividindo por 2. os parênteses são
        // necessários para a soma acontecer primeiro, senão o java dividiria só o n2
        // por 2 e depois somaria com o n1
        double media = (n1 + n2) / 2;
        // o if é o "se" do Portugol. ele só executa o bloco se a condição for
        // verdadeira. o "==" compara se os dois valores são iguais (aqui, se a média é
        // exatamente 10). não confundir com o "=", que atribui valor
        if (media == 10) {

            // exibe a mensagem de aprovação com distinção quando a média é 10
            System.out.println("Aprovado com destinção!");

            // o else if é o "senao se" do Portugol. só é testado se o if de cima for falso.
            // o ">=" significa maior ou igual, ou seja, aprova com média 7 ou mais
        } else if (media >= 7) {

            // exibe a mensagem de aprovado quando a média está entre 7 e menos de 10
            System.out.println("Aprovado!");

            // o else é o "senao" do Portugol. ele não tem condição, executa quando todas as
            // de cima foram falsas, ou seja, quando a média é menor que 7
        } else {

            // exibe a mensagem de reprovado
            System.out.println("Reprovado");

        }
    }

}