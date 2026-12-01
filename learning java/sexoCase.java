import java.util.Scanner;

public class sexoCase {
    
public static void main(String[] args) {
    
Scanner ler = new Scanner (System.in);

System.out.println("Digite seu sexo(M-F): ");
String sexo = ler.nextLine();
switch (sexo) { // é o escolha do java, funciona igual so tem uma escrita diferente.

    case "M": // caso 1 ou primeiro caso. ele compara a resposta do usuário e se for essa ele executa o caso

    System.out.println(" Masculino ");

    break; // funciona como o interrompa, ele é necessario nessa estrutura porque se não ele ja cai pro proximo caso automaticamente

    case "F": // caso 2 ou segundo caso. ele compara a resposta do usuário e se for essa ele executa o caso

    System.out.println(" Feminino ");


    break; // funciona como o interrompa, ele é necessario nessa estrutura porque se não ele ja cai pro proximo caso automaticamente

    default: // outrocaso, ele funciona quando nem o primeiro ou o segundo caso se adequam a condição escolhida pelo usuário.

    System.out.println("Sexo invalido!");

    
}

}

}
