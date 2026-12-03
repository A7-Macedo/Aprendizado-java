import java.util.ArrayList;
import java.util.Scanner;

public class aluno {

    public static void main(String[] args) {

        ArrayList<String> alunos = new ArrayList<>();
        Scanner ler = new Scanner(System.in);
        String aluno, menu;
        boolean inicio = true; // boolean significa umma variavel do tipo logico. funcionam exatamente igual
                               // tendo dois valores. true/false

        while (inicio) {

            System.out
                    .print("1 - cadastrar novo aluno" + "\n" + "2 - Listar alunos" + "\n" + "3 - Consultar aluno" + "\n"
                            + "4 - sair" + "\n" + "Qual opção você deseja escolher: ");
            menu = ler.nextLine();
            switch (menu) {
                case "1":

                    System.out.print("Digite o nome do aluno: ");
                    aluno = ler.nextLine(); // oque você quer salvar use no singular
                    alunos.add(aluno); // lista no plurar
                    System.out.println("201");

                    break;

                case "2":

                    System.out.println(alunos);
                    System.out.println("200");

                    break;

                case "3":

                System.out.print("Digite o nome do aluno que deseja consultar: ");
                String alunoConsulta = ler.nextLine();
                if (alunos.contains(alunoConsulta)) { // ele entra na lista de aluno e verifica se ele existe. ou seja, o contains pega a resposta do usuario e compara para verificar se a informação e verdadeira
                    System.out.println(alunos);
                    System.out.println("200");
                } else {
                    System.out.println("ALuno não encontrado");
                    System.out.println("400");
                }

                    break;

                case "4":

                    inicio = false;

                    break;

            }
        }

    }

}
