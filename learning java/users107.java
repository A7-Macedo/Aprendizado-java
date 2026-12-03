import java.util.*;

public class users107 {

    public static void main(String[] args) {
        ArrayList<String> usuarios = new ArrayList<>(); // defina a variavel que você decidir como uma lista
        Scanner ler = new Scanner (System.in);
        System.out.print("Digite seu nome: ");
        String nome = ler.nextLine();
        usuarios.add(nome); // ele vai salvar o nome de usuarios dentro da lista
        System.out.println(usuarios); // vai exibir todos os nomes da lista 
    }

}
