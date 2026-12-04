import java.util.Scanner;

public class calculoFrete {
    
public static void main(String[] args) {
    
Scanner ler = new Scanner(System.in);

double valorCompra, distanciaEntrega, valorFrete;

System.out.println("=========================" + " Sistema de calculo frete " + "=========================");

System.out.println("Informe o valor total da compra: ");
valorCompra = ler.nextDouble();
System.out.println("Informe a distancia de entrega em km: ");
distanciaEntrega = ler.nextDouble();

if (valorCompra >= 150.00 && distanciaEntrega <= 10) {
    
valorFrete = 0;
System.out.println("Frete Gratis");

} else if (valorCompra >=  100.00 || distanciaEntrega <= 5 ){

    valorFrete = 10;
    System.out.println("Frete Reduzido");

} else {
    valorFrete = 20;
    System.out.println("Frete Normal");
}

System.out.println("=============" + " Resumo do pedido " + "========================");
System.out.println("valor da compra: R$: " + valorCompra);
System.out.println("Distancia de entrega:  " + distanciaEntrega + " km");
System.out.println("Valor frete: R$: " + valorFrete);
System.out.println("Total do pedido: R$: " + valorCompra + valorFrete);
System.out.println("================================================================");

}

}
