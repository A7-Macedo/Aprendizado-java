
import java.util.Scanner;

public class somaGauss {


    public static void main(String[] args) {

        // cria o objeto Scanner chamado "ler", que lê o que vem do teclado
        Scanner ler = new Scanner(System.in);


        int n, soma = 0, i;

        System.out.println("Informe um número inteiro positivo: ");
        n = ler.nextInt();

   
        if (n <= 0) {
            System.out.println("Valor inválido! Informe um número inteiro positivo.");
        } else {
   
            for (i = 1; i <= n; i++) {
                soma = soma + i;
            }

            System.out.println("Número informado: " + n);
            System.out.println("A soma de 1 até " + n + " é igual a: " + soma);
        }
    }

}