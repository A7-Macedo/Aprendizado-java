
// o import traz uma ferramenta pronta do java para dentro do programa. aqui trouxe o Scanner, que serve para ler o que o usuário digita no teclado (funciona como o "leia" do Portugol)
import java.util.Scanner;

// o nome da classe. é o nome do programa, e tem que ser igual ao nome do arquivo
public class sexoCase {

    // o main é o ponto de partida, é onde o java começa a executar. funciona como o
    // "inicio" do Portugol
    public static void main(String[] args) {

        // cria o objeto Scanner chamado "ler". o System.in diz que a leitura vem do
        // teclado. a partir daqui, é com o "ler" que a gente pega o que o usuário
        // digita
        Scanner ler = new Scanner(System.in);

        // exibe o texto que está dentro das aspas e pula uma linha no final. funciona
        // como o escreval, serve para avisar o usuário o que ele precisa digitar
        System.out.println("Digite seu sexo(M-F): ");
        // cria a variável sexo do tipo String (texto) e guarda nela o que o usuário
        // digitou. o nextLine() lê a linha inteira até o usuário apertar enter, igual o
        // "leia" do Portugol
        String sexo = ler.nextLine();
        // é o escolha do java, funciona igual só tem uma escrita diferente. o valor da
        // variável sexo que está dentro dos parênteses é comparado com cada case lá
        // dentro
        switch (sexo) {

            // caso 1 ou primeiro caso. ele compara a resposta do usuário e se for essa ele
            // executa o caso. o valor vem entre aspas porque é String, e depois dele vão os
            // ":" no lugar das chaves
            case "M":

                // exibe a palavra Masculino na tela. como está entre aspas, mostra exatamente o
                // texto
                System.out.println(" Masculino ");

                // funciona como o interrompa, ele é necessário nessa estrutura porque se não
                // ele já cai pro próximo caso automaticamente
                break;

            // caso 2 ou segundo caso. ele compara a resposta do usuário e se for essa ele
            // executa o caso
            case "F":

                // exibe a palavra Feminino na tela
                System.out.println(" Feminino ");

                // funciona como o interrompa, ele é necessário nessa estrutura porque se não
                // ele já cai pro próximo caso automaticamente
                break;

            // outrocaso, ele funciona quando nem o primeiro ou o segundo caso se adequam a
            // condição escolhida pelo usuário. por ser o último, não precisa do break
            default:

                // exibe a mensagem de erro quando a resposta não é nem M nem F
                System.out.println("Sexo invalido!");

        }

    }

}