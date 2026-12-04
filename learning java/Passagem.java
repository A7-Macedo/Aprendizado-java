import java.util.Scanner;

public class Passagem {
    
public static void main(String[] args) {
    
Scanner ler = new Scanner(System.in);

double valorPassagem = 120.00;
String dataVolta = "";

System.out.println("===================================" + "\n" + "Sistema de Passagem" + "\n" + "===================================");

System.out.println("Informe a cidade de origem: ");
String origem = ler.nextLine();
System.out.println("Informe a cidade de destino: ");
String destino = ler.nextLine();
System.out.println("Informe a data de ida: ");
String dataIda = ler.nextLine();

System.out.println("Você deseja comprar passagem ida e volta?" + "\n" + "1 - somente ida" + "\n" + "2 - Ida e volta " + "\n" + "Qual você deseja escolher: ");
int tipoViajem = ler.nextInt();

if (tipoViajem == 2) {
    System.out.println("Informe a data de volta: ");
    dataVolta = ler.nextLine();
}

System.out.println("Informe a quantidade de passageiros: ");
int quantPassageiros = ler.nextInt();

double valorTotal = valorPassagem * quantPassageiros;

if (tipoViajem == 2) {
    
valorTotal = valorTotal * 2;

}

System.out.println("===============" + " Resumo Consulta " + "===============");
System.out.println("Origem: " + origem);
System.out.println("Destino: " + destino);
System.out.println("Data de ida: " + dataIda);

if (tipoViajem == 2 ) {
    
System.out.println("Data de volta: " + dataVolta);
System.out.println("Tipo de passagem ida e volta!");
} else {

System.out.println("Tipo de viagem so ida! ");
}

System.out.println("Quantidade de passageiros: " + quantPassageiros);
System.out.println("Valor por trecho: R$: " + valorPassagem);
System.out.println("Valor total: R$: " + valorTotal);

}

}
