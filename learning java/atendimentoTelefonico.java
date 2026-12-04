import java.util.Scanner;

public class atendimentoTelefonico {
    
public static void main(String[] args) {
    
int opcao; 
Scanner ler = new Scanner (System.in); 


System.out.println("=======================" + " Bem-vindo ao atendimento digital " + "=============================");

System.out.println("Para continuar, escolha uma das opções abaixo " + "\n" + "1 - Consultar planos de internet " + "\n" + "2 - Consultar Faturas " + "\n" + "3 - Solicitar suporte tecnico" + "\n" + "4 - Conhecer ofertas e promoções"
    + "5 - falar com atendente" + "\n" + "Digite a opção desejada: ");
opcao = ler.nextInt();

switch (opcao) {
    case 1:
        
    System.out.println("Você selecionou: Planos de Internet");
    System.out.println("Confira nossos planos disponiveis. ");

        break;

        case 2: 

        System.out.println("você selecionou: Faturas e pagamentos");
        System.out.println("Consulte suas faturas e situação financeira.");

        break;

        case 3:
            
        System.out.println("Você selecionou: Suporte Tecnico");
        System.out.println("Seu atendimento tecnico sera iniciado");

        break;

        case 4:

        System.out.println("Você selecionou: Ofertas e promoções");
        System.out.println("Confira nossas ofertas especiais.");

        break; 

        case 5:

        System.out.println("Você selecionou: Falar com atendente");
        System.out.println("Aguarde enquanto transferimos sua ligação.");

        break;
    default:

    System.out.println("Opção invalida!");
    System.out.println("Por favor renicicie o atendimento");
        break;
}

System.out.println("Obrigado por entrar em contato conosco");

}

}
