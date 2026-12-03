import java.util.ArrayList;
import java.util.Scanner;

public class users108 {

    public static void main(String[] args) {
        
        ArrayList<String> usuarios = new ArrayList<>();
        Scanner ler = new Scanner (System.in);
        System.out.print("1 - cadastrar usuário" + "\n" + "2 - sair" + "\n" + "Escolha uma das opções acima: ");
        String cadastro = ler.nextLine();

        while (cadastro.equals("2")) {
            
        System.out.println("Tudo bem, obrigado por usar nosso app");
        break;
        }
        while (cadastro.equals("1")) { // se a resposta do usuario for != de 1 ele nao entra aqui
            
        System.out.println("Digite o nome do usuário: ");
        String nome = ler.nextLine();
        usuarios.add(nome); // adiciona um usuario a lista de usuarios

        // essa pergunta e uma opção do usuario registrar uma nova pessoa ou entao sair
        System.out.print("1 - Registrar novo usuário" + "\n" + "2 - sair " + "\n" + "Escolha uma das opções acima: ");
        cadastro = ler.nextLine();
        System.out.println("Usuarios " + usuarios + " cadastrado(s) com sucesso");
    }
    }
    
}
