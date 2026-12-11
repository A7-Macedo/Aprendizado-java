import java.util.Scanner;

public class registroProducao {

       public static void main(String[] args) {

       
        Scanner ler = new Scanner(System.in);

        int quantidade, total = 0, turnos = 0;

        System.out.println("===== Registro de Produção =====");

        do {

            System.out.println("Informe a quantidade de peças produzidas (0 para encerrar): ");
            quantidade = ler.nextInt();

            if (quantidade > 0) {
                total = total + quantidade;
                turnos++;
            } else if (quantidade < 0) {
                System.out.println("Valor inválido! Informe um número positivo.");
            }

        } while (quantidade != 0);

        
        if (turnos == 0) {
            System.out.println("Nenhum registro de produção foi realizado.");
        } else {
            double media = total / turnos;

            System.out.println("==============================");
            System.out.println("Resumo da produção");
            System.out.println("==============================");
            System.out.println("Total de peças produzidas: " + total);
            System.out.println("Quantidade de turnos registrados: " + turnos);
            System.out.println("Média de produção por turno: " + media);
        }
    }

}