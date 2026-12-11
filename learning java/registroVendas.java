
import java.util.Scanner;


public class registroVendas {
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        double valor, totalVendas = 0, mediaVendas;
        int quantidadeVendas = 0;
        String continuar;

        System.out.println("===== Registro de Vendas =====");

        do {
            System.out.println("Informe o valor da venda: ");
            valor = ler.nextDouble();

            while (valor <= 0) {
                System.out.println("Valor inválido! A venda deve ser maior que zero.");
                System.out.println("Informe o valor da venda: ");
                valor = ler.nextDouble();
            }

            
            totalVendas = totalVendas + valor;
            quantidadeVendas++;

            
            System.out.println("Deseja registrar outra venda? (S - sim / N - não)");
            continuar = ler.next(); 
            // o next é similar ao nextLine, só que ele lê apenas uma palavra:
            // quando o usuário digita um espaço, ele para de ler ali
            // exemplo: Felippe Nascimento. ele só guardará Felippe.


        } while (continuar.equalsIgnoreCase("S"));


        mediaVendas = totalVendas / quantidadeVendas;

        System.out.println("==============================");
        System.out.println("Resumo das vendas");
        System.out.println("==============================");
        System.out.println("Valor total das vendas: R$ " + totalVendas);
        System.out.println("Quantidade de vendas registradas: " + quantidadeVendas);
        System.out.println("Valor médio das vendas: R$ " + mediaVendas);
    }

}