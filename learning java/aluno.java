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
                            + "4 - deletar aluno " + "\n" + "5- atualizar aluno " + "\n" + "6 - sair" + "\n" + "Qual opção você deseja escolher: ");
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

                    System.out.print("Qual é o nome do aluno que você deseja excluir: ");
                    String alunoDelet = ler.nextLine();
                    if (alunos.remove(alunoDelet)) {
                        
                    System.out.println("Aluno excluido");
                    System.out.println("200");

                    } else {

                    System.out.println("Aluno não encontrado");
                    System.out.println("400");

                    }

                    break;

                    case "5": 

                    System.out.print("Digite o nome do aluno em que você deseja atualizar as informações: ");
                    aluno = ler.nextLine();
                    if (alunos.contains(aluno)) {
                    int i = alunos.indexOf(aluno); // isso é para saber a posição do aluno que você deseja atualizar, ou seja, descobrir o id do aluno desejado
                    System.out.print("Digite o novo nome do aluno: ");
                    String UpdAluno = ler.nextLine();    
                    alunos.set(i, UpdAluno); // 
                    System.out.println("200");

                    } else {
                        System.out.println("Aluno não encontrado");
                        System.out.println("400");
                    }
                        
                    

                    break;

                case "6":

                System.out.println("Obrigado por usar nossa aplicação");
                    inicio = false;

                    break;

            }
        }

    }

}
