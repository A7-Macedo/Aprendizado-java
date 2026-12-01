
// o import traz uma ferramenta pronta do java para dentro do programa. aqui trouxe o Scanner, que serve para ler o que o usuário digita no teclado (funciona como o "leia" do Portugol). nesse código ele não está sendo usado
import java.util.Scanner;

// o nome da classe. é o nome do programa, e tem que ser igual ao nome do arquivo
public class sequenciaNumerica {

    // o main é o ponto de partida, é onde o java começa a executar. funciona como o
    // "inicio" do Portugol
    public static void main(String[] args) {
        // cria a variável i do tipo int (número inteiro) e guarda o valor 0 nela. o "="
        // aqui atribui, igual o "<-" do Portugol. o 0 é onde a contagem começa
        int i = 0;
        // o while repete tudo que está dentro das chaves enquanto a condição for
        // verdadeira. funciona como o faça enquanto, enquanto i <= 20, faça... ou seja,
        // repete enquanto i for menor ou igual a 20
        while (i <= 20) {
            // exibe o valor de i na tela e pula uma linha no final. funciona como o
            // escreval. sem aspas, ele mostra o conteúdo da variável e não o texto "i"
            System.out.println(i);
            // incremento, soma 1 ao valor de i a cada volta do laço, por isso a contagem
            // vai de 0 até 20. há três formas de fazer isso, sao elas, i = i + 1 / i += 1 e
            // i++
            i++;
        }

        // quando i chega em 21 a condição deixa de ser verdadeira, o laço termina e o
        // programa segue para o final
    }

}