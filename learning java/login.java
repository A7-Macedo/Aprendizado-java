import java.util.Scanner;

public class login {
    
public static void main(String[] args) {
    
    
    String username; 
    String password;

    do {

        
        Scanner ler = new Scanner(System.in);
        
        System.out.println("Digite o seu nome de usuario: ");
        username = ler.nextLine();
        System.out.println("Digite a sua senha: ");
        password = ler.nextLine();
         
    }
    while (!username.equalsIgnoreCase("A7") || !password.equalsIgnoreCase("adm")); 
    System.out.println("Seja bem-vindo a petrópolis");
}

}
