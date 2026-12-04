import java.util.Scanner;

public class totemAutoatendimento {

public static void main(String[] args) {
    
Scanner ler = new Scanner(System.in);

int opcao, quantidade;
String continuar;
double preco, subtotal, totalPedido = 0;

continuar = "S";

System.out.println("=================" + "\n" + "AutoAtendimento" + "\n" + "==================");

do  {

    System.out.println(" 1 - Hamburguer  R$: 18,00 " + "\n" + "2 - X-Bacon R$: 24,00" + "\n" + "3 - Batata Frita  R$: 12,00"
    + "\n" + "4 - refrigerante" + "\n" + "5 - Suco R$: 8,00" + "\n" + "6 - Finalizar Pedido" + "\n" + "==========================");
    
    opcao = ler.nextInt();

    switch (opcao) {
        case 1:
            
        preco = 18.00;
        System.out.println("Produto selecionado: Hamburguer");
            break;

            case 2:

                   preco = 24.00;
        System.out.println("Produto selecionado: X-Bacon");

        break;
        case 3:

               preco = 12.00;
        System.out.println("Produto selecionado: Batata frita");

        break;
        case 4:

               preco = 7.00;
        System.out.println("Produto selecionado: Refrigerante");

        break;
        case 5:

               preco = 8.00;
        System.out.println("Produto selecionado: Suco");

        break;
        case 6:

               preco = 0;
               continuar = "N";
        System.out.println(" Finalizando pedido...");

        break;
    
        default:

        preco = 0;
        System.out.println("Opção invalida");
            break;
    }

    if (opcao >= 1 && opcao <= 5) {
        System.out.println("Digite a quantidade desejada: ");
        quantidade = ler.nextInt();
    
        subtotal = preco * quantidade;
        totalPedido = totalPedido + subtotal;
        
        System.out.println("Deseja adicionar outro produto? " + "\n" + "S - sim " + "\n" + "N - não" );
        continuar = ler.nextLine();
    }
    
} while (continuar == "N");
    System.out.println("==============" + "\n" + " Resumo do pedido " + "\n" + "===================================");
    System.out.println("Valor total do pedido: R$: " + totalPedido);
    System.out.println("Obrigado pela preferencia!");
    System.out.println("============================================");
}

}
