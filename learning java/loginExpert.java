import java.util.Scanner;

public class loginExpert {

    public static void main(String[] args) {
        
        String[] usuario = {"Arthur", "12345"}; // vetor, essa variavel "usuario" armazena  valores infinitamente ate que eu defina o ultimo. ele começa apartir do 0.
        String username, password;

        do { // repita essa estrutura
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite seu nome de usuário: ");
        username = ler.nextLine();
        System.out.println("Digite sua senha: ");
        password = ler.nextLine();
        } while(!username.equals(usuario[0]) || !password.equals(usuario[1])); // até que o nome do usuario seja igual o nome que esta na casa 0 do vetor, o mesmo pra password, 
        //  a exclamação antes de username/password significa não. ela serve para dizer que se o usuario não é igual a vetor 0 entao na faz nada
        System.out.println("Bem-vindo a petrópolis!");

        

    }
    
}
