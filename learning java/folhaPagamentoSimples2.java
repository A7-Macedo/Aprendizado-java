import java.util.Scanner;

public class folhaPagamentoSimples2 {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);
        System.out.print("Digite o nome do funcionario: ");
        String nome = ler.nextLine();
        System.out.print("Digite quanto você ganha por hora: ");
        float ganhoHora = ler.nextFloat();
        System.out.print("Quantas horas você trabalha no mês: ");
        float horaMes = ler.nextFloat();
        double salarioBruto = ganhoHora * horaMes;
        double ir = 0;

        // a repetição de estruturas incomoda e pesa muito o codigo, para combar isso,
        // caso tenha variaveis rapetidas em mais de uma condição (if). é possivel
        // otimizar isso aplicando ela pra todas

        if (salarioBruto <= 900) {
            ir = 0;

        } else if (salarioBruto > 900 & salarioBruto <= 1500) {

            ir = salarioBruto * 0.05;

        } else if (salarioBruto > 1500 & salarioBruto <= 2500) {

            ir = salarioBruto * 0.10;

        } else if (salarioBruto > 2500) {

            ir = salarioBruto * 0.20;

        }

        double sindicato = salarioBruto * 0.03;
        double Fgts = salarioBruto * 0.11;
        double inss = salarioBruto * 0.10;
        double totalDes = (inss + sindicato);
        double salarioLiq = salarioBruto - totalDes;

        System.out.println("Você gastou R$: " + inss + " de inss");
        System.out.println("Você Gastou R$: " + ir + " de imposto de renda");
        System.out.println("Você gastou R$: " + Fgts + " de fgts");
        System.out.println("o gasto total dos descontos foi de: R$: " + totalDes);
        System.out.println("O salario Bruto foi de: R$: " + salarioBruto);
        System.out.println("O salario Liquido foi de: R$: " + salarioLiq);
    }

}
