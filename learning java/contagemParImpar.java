import java.util.Scanner;

public class contagemParImpar {

    public static void main(String[] args) {
        int i = 1;
        int nmr;
        int quantImpar = 0 , quantPar = 0;
        while(i <= 10) {
            Scanner ler = new Scanner (System.in);
            System.out.println("Digite 10 números inteiros: ");
            nmr = ler.nextInt();
            if (nmr % 2 == 0 ) {
                quantPar++;
            } else {
                quantImpar++;
            }

            i++;
            
        }
        System.out.println("Quantidade de pares: " + quantPar);
        System.out.println("Quantidade de Impar: " + quantImpar);
    }
    
}
