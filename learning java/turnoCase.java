import java.util.Scanner;

public class turnoCase {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("Digite o turno em que você estuda(M-T-N): ");
        String turno = ler.nextLine();
        switch (turno) {
            case "M":

                System.out.println("Bom Dia!");

                break;

            case "T":

                System.out.println("Boa tarde!");

                break;

            case "N":

                System.out.println("Boa Noite!");

                break;

            default:

                System.out.println("Turno invalido!");
                break;
        }

    }

}
