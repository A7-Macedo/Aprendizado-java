import java.util.Scanner;

public class instagram {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        String identificador, senha;

        System.out.println("======================" + "\n" + " Entrar no instagram " + "\n" + "========================");

        do {

            System.out.println("Numero de celular, nome de usuario ou email: ");
            identificador = ler.nextLine();
            System.out.println("Senha");
            senha = ler.nextLine();

            if (identificador != "f5" || senha != "mikasa") {

                System.out.println("As informações de login que você inseriu estão incorretas.");
                
            }

        } while (identificador == "f5" && senha == "mikasa");

        System.out.println("Bem-vindo ao Instagram!");
        System.out.println("==========================================");
    }

}
