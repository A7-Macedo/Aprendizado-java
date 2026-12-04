import java.util.Scanner;

public class tabelaPreco {

    public static void main(String[] args) {
        
    Scanner ler = new Scanner(System.in);

    double valorFinanciado, taxaJuros, parcela;
    double juros,amortizacao,saldoDevedor;
    double totalPago, totalJuros;
    int quantParcelas, i;

    System.out.println("======================" + "\n" + "Simulador de financiamento " + "\n" + "=============================" + "\n");
    System.out.println("Informe o valor financiado: ");
    valorFinanciado = ler.nextDouble();
    System.out.println("Informe a taxa de juros mensal(%): ");
    taxaJuros = ler.nextDouble();
    System.out.println("Informe a quantidade de parcelas: ");
    quantParcelas = ler.nextInt();

    taxaJuros = taxaJuros / 100;

   // parcela = valorFinanciado * (taxaJuros * (1 + taxaJuros) ^ quantParcelas) / ((1 + taxaJuros) ^ quantParcelas - 1);
    parcela = valorFinanciado * Math.pow((taxaJuros * (1 + taxaJuros)) , quantParcelas) / Math.pow((1 + taxaJuros) , quantParcelas - 1);

    saldoDevedor = valorFinanciado;
    totalPago = 0;
    totalJuros = 0;

    System.out.println("=================" + " Tabela de Financiamento " + "======================");
    for( i = 1; i <= quantParcelas; i++) {

        juros = saldoDevedor * taxaJuros;
        amortizacao = parcela - juros;
        saldoDevedor = saldoDevedor - amortizacao;
        totalPago = totalPago + parcela;
        totalJuros = totalJuros + juros;
        System.out.println(i + " | R$: " + parcela + " | R$: " + juros + " | R$: " + amortizacao + " | R$: " + saldoDevedor);
    }

    System.out.println("====================" + " Resumo do financiamento " + "=================================");
    System.out.println("Valor financiado R$: " + valorFinanciado);
    System.out.println("Valor da parcela R$: " + parcela);
    System.out.println("Total pago R$: " + totalPago);
    System.out.println("Total de juros R$: " + totalJuros);
    System.out.println("====================================================");

    }
    
}
