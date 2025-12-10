import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Vetor vetor = new Vetor();

        int opcao = 0;

        do {
            System.out.println("\n     MENU      ");
            System.out.println("1 - Inserir aluno");
            System.out.println("2 - Listar todos os alunos");
            System.out.println("3 - Exibir aluno com maior nota");
            System.out.println("4 - Exibir aluno com menor nota");
            System.out.println("5 - Calcular média da turma");
            System.out.println("6 - Pesquisar aluno por nome");
            System.out.println("7 - Excluir aluno por nome");
            System.out.println("8 - Exibir quantidade de alunos");
            System.out.println("9 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {

                case 1:
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();

                    System.out.print("Nota do aluno: ");
                    double nota = sc.nextDouble();

                    vetor.inserir(new Aluno(nome, nota));
                    System.out.println("Aluno inserido com sucesso!");
                    break;

                case 2:
                    vetor.listar();
                    break;

                case 3:
                    Aluno maior = vetor.maiorNota();
                    if (maior != null)
                        System.out.println("Aluno com maior nota: " + maior);
                    else
                        System.out.println("Nenhum aluno cadastrado.");
                    break;

                case 4:
                    Aluno menor = vetor.menorNota();
                    if (menor != null)
                        System.out.println("Aluno com menor nota: " + menor);
                    else
                        System.out.println("Nenhum aluno cadastrado.");
                    break;

                case 5:
                    System.out.println("Média da turma: " + vetor.mediaNotas());
                    break;

                case 6:
                    System.out.print("Digite o nome do aluno: ");
                    String busca = sc.nextLine();

                    if (vetor.pesquisar(busca))
                        System.out.println("Aluno encontrado!");
                    else
                        System.out.println("Aluno não encontrado.");
                    break;

                case 7:
                    System.out.print("Digite o nome do aluno para excluir: ");
                    String excluir = sc.nextLine();

                    if (vetor.excluir(excluir))
                        System.out.println("Aluno removido com sucesso!");
                    else
                        System.out.println("Aluno não encontrado.");
                    break;

                case 8:
                    System.out.println("Quantidade de alunos: " + vetor.quantidade());
                    break;

                case 9:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 9);

        sc.close();
    }
}
