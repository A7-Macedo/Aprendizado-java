import java.util.Scanner;

public class caixaEletronico {
    
public static void main(String[] args) {
    
Scanner ler = new Scanner (System.in);

int opcao;
double saldo, valorOperacao;
double limiteCredito, limiteDisponivel;

saldo = 1000.00;
limiteCredito = 500.00;
limiteDisponivel = limiteCredito;

System.out.println("==============================" + " Caixa Eletronico " + "==========================================");

System.out.println("Bem-vindo ao nosso banco!");

System.out.println("1 - Consultar saldo" + "\n" + "2 - Realizar saque" + "\n" + "3 - realizar deposito"
    + "\n" + "4 - Consultar limite dísponivel" + "\n" + " 5- Encerrar atendimento" + "\n" + "Qual opção você deseja escolher: "
);
    opcao = ler.nextInt();
    switch (opcao) {
    case 1:
        
    System.out.println("Seu saldo atual é: R$: " + saldo);

        break;

        case 2: 

        System.out.println("Informe o valor que deseja sacar: ");
        valorOperacao = ler.nextDouble();
        if (valorOperacao > 0 && valorOperacao <= saldo) {
            
            saldo = saldo - valorOperacao;

        } else {
            System.out.println("Não foi possivel realizar seu saque");
            System.out.println("Verifique o valor informado e seu saldo");
        }

        break;

        case 3:

        System.out.println("Digite o valor que deseja depositar: ");
        valorOperacao = ler.nextDouble();
        if (valorOperacao > 0) {
            saldo = saldo + valorOperacao;
            System.out.println("Deposito realizado com sucesso!");
            System.out.println("Novo saldo: R$: " + saldo);
        } else {
            System.out.println("Valor de deposito invalido");
        }

        break;


        case 4:

        System.out.println("Informe o valor ultilizado do limite de credito: ");
        valorOperacao = ler.nextDouble();
        if (valorOperacao >= 0 && valorOperacao <= limiteCredito) {
            limiteDisponivel = limiteCredito - valorOperacao;
            System.out.println("Limite total: R$:" + limiteCredito);
            System.out.println("Limite ultilizado: R$:" + valorOperacao);
            System.out.println("Limite disponivel: R$:" + limiteDisponivel);
        } else {
            System.out.println("Valor informado inválido!");
        }

        break;

        case 5:
            System.out.println("Atendimento encerrado");
            System.out.println("Obrigado por usar nosso banco!");
            break;

    default:

    System.out.println("Opção invalida!");
    System.out.println("Selecione uma das opções disponiveis");

        break;
}

System.out.println("========================================================================");

}

}
