
// o import traz uma ferramenta pronta do java para dentro do programa. aqui trouxe o Scanner, que serve para ler o que o usuário digita no teclado (funciona como o "leia" do Portugol)
import java.util.Scanner;

// o nome da classe. é o nome do programa, e tem que ser igual ao nome do arquivo
public class soma {

    // o main é o ponto de partida, é onde o java começa a executar. funciona como o
    // "inicio" do Portugol
    public static void main(String[] args) {

        // cria o objeto Scanner chamado "ler". o System.in diz que a leitura vem do
        // teclado. a partir daqui, é com o "ler" que a gente pega o que o usuário
        // digita
        Scanner ler = new Scanner(System.in);
        // exibe o texto que está dentro das aspas e pula uma linha no final. funciona
        // como o escreval, serve para avisar o usuário o que ele precisa digitar
        System.out.println("Digite um número: ");
        // cria a variável n1 do tipo double (número com casas decimais, igual o "real"
        // do Portugol) e guarda nela o número digitado. o nextDouble() lê um número
        // decimal, igual o "leia" do Portugol
        double n1 = ler.nextDouble();
        // exibe o texto pedindo o segundo número
        System.out.println("Digite o segundo número: ");
        // cria a variável n2 do tipo double e guarda o segundo número digitado, da
        // mesma forma que o n1
        double n2 = ler.nextDouble();
        // cria a variável soma do tipo double e guarda nela o resultado de n1 + n2. o
        // "=" atribui, igual o "<-" do Portugol, e o "+" aqui soma os dois números
        // porque são variáveis numéricas
        double soma = n1 + n2;
        // exibe tudo que está dentro das aspas. funciona como um escreva/escreval. o
        // "+" é o complemento de exibição ou seja, ele exibe a variável junto com o
        // texto
        System.out.println("A soma dos seus números é igual a: " + soma);

    }

}