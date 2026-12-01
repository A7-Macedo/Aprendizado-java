
// o import traz uma ferramenta pronta do java para dentro do programa. aqui trouxe o Scanner, que serve para ler o que o usuário digita no teclado (funciona como o "leia" do Portugol)
import java.util.Scanner;

// o nome da classe. é o nome do programa, e tem que ser igual ao nome do arquivo
public class turnoCase {

    // o main é o ponto de partida, é onde o java começa a executar. funciona como o
    // "inicio" do Portugol
    public static void main(String[] args) {
        // cria o objeto Scanner chamado "ler". o System.in diz que a leitura vem do
        // teclado. a partir daqui, é com o "ler" que a gente pega o que o usuário
        // digita
        Scanner ler = new Scanner(System.in);

        // exibe o texto que está dentro das aspas e pula uma linha no final. funciona
        // como o escreval, serve para avisar o usuário o que ele precisa digitar
        System.out.println("Digite o turno em que você estuda(M-T-N): ");
        // cria a variável turno do tipo String (texto) e guarda nela o que o usuário
        // digitou. o nextLine() lê a linha inteira até o usuário apertar enter, igual o
        // "leia" do Portugol
        String turno = ler.nextLine();
        // é o escolha do java, funciona igual só tem uma escrita diferente. o valor da
        // variável turno que está dentro dos parênteses é comparado com cada case lá
        // dentro
        switch (turno) {
            // caso 1 ou primeiro caso. ele compara a resposta do usuário e se for essa ele
            // executa o caso. o valor vem entre aspas porque é String, e depois dele vão os
            // ":" no lugar das chaves
            case "M":

                // exibe a palavra Bom Dia! na tela. como está entre aspas, mostra exatamente o
                // texto
                System.out.println("Bom Dia!");

                // funciona como o interrompa, ele é necessário nessa estrutura porque se não
                // ele já cai pro próximo caso automaticamente
                break;

            // caso 2 ou segundo caso. ele compara a resposta do usuário e se for essa ele
            // executa o caso
            case "T":

                // exibe a palavra Boa tarde! na tela
                System.out.println("Boa tarde!");

                // funciona como o interrompa, ele é necessário nessa estrutura porque se não
                // ele já cai pro próximo caso automaticamente
                break;

            // caso 3 ou terceiro caso. ele compara a resposta do usuário e se for essa ele
            // executa o caso
            case "N":

                // exibe a palavra Boa Noite! na tela
                System.out.println("Boa Noite!");

                // funciona como o interrompa, ele é necessário nessa estrutura porque se não
                // ele já cai pro próximo caso automaticamente
                break;

            // outrocaso, ele funciona quando nenhum dos casos anteriores se adequam a
            // condição escolhida pelo usuário
            default:

                // exibe a mensagem de erro quando a resposta não é nem M, nem T, nem N
                System.out.println("Turno invalido!");
                // aqui o break no último caso não é obrigatório, mas não atrapalha em nada
                break;
        }

    }

}