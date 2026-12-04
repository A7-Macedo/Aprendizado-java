import java.util.Scanner;

public class sistemaAutoabastecimento {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        String tipoCombustivel, continuar;
        double litros, precoLitro, valorAbastecido, totalArrecadado;

        totalArrecadado = 0;
        continuar = "S";

        System.out.println("====================" + "\n" + "Sistema de abastecimento " + "\n" + "====================");

        while (continuar == "S") {

            System.out.println(
                    "Escolha o tipo de combustivel" + "\n" + "G - gasolina" + "\n" + "E - Etanol" + "D - diesel"
                            + "\n" + "Qual combustivel você deseja colocar: ");
            tipoCombustivel = ler.nextLine();
            System.out.println("Quantos litros de " + tipoCombustivel + " Você deseja colocar: ");
            litros = ler.nextDouble();
            if (tipoCombustivel == "G") {

                precoLitro = 6.00;

            } else if (tipoCombustivel == "E") {
                precoLitro = 4.00;
            } else if (tipoCombustivel == "D") {
                precoLitro = 5.50;
            } else {
                precoLitro = 0;
                System.out.println("Tipo de combustivel invalido!");
            }
            if (precoLitro > 0 && litros > 0) {

                valorAbastecido = litros * precoLitro;
                totalArrecadado = totalArrecadado + valorAbastecido;

                System.out.println("O valor do abastecimento foi de: " + valorAbastecido);
            }
            System.out.println("Deseja realizar outro abastecimento?" + "\n" + "S - sim" + "\n" + "N - não");
            continuar = ler.nextLine();
        }

        System.out.println("===============" + "\n" + "Fechamento" + "\n" + "============================");
        System.out.println("O valor arrecadado R$:" + totalArrecadado);
    }

}
