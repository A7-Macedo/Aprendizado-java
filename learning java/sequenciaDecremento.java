// o nome da classe. é o nome do programa, e tem que ser igual ao nome do arquivo
public class sequenciaDecremento {

    // o main é o ponto de partida, é onde o java começa a executar. funciona como o
    // "inicio" do Portugol
    public static void main(String[] args) {

        // cria a variável i do tipo int (número inteiro) e guarda o valor 20 nela. o
        // "=" aqui atribui, igual o "<-" do Portugol
        int i = 20;

        // o while é o "enquanto" do Portugol. ele repete tudo que está dentro das
        // chaves enquanto a condição for verdadeira, ou seja, enquanto i for maior ou
        // igual a 0
        while (i >= 0) {

            // exibe o valor de i na tela e pula uma linha no final. funciona como o
            // escreval. sem aspas, ele mostra o conteúdo da variável e não o texto "i"
            System.out.println(i);
            // subtrai 1 do valor de i a cada volta do laço, por isso a contagem vai de 20
            // até 0. i = i - 1 ou i -= 1 é igual a i--. funciona da mesma maneira
            i--;

            // se não tivesse o i--, o i ficaria sempre 20 e o laço nunca terminaria (laço
            // infinito)
        }

    }

}