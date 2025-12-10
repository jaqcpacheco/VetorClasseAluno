public class Vetor {

    private Aluno[] alunos;
    private int tamanho;

    public Vetor() {
        alunos = new Aluno[10]; // capacidade inicial
        tamanho = 0;
    }

    // Aumentar capacidade (duplica o tamanho do vetor)

    private void aumentarCapacidade() {
        if (tamanho == alunos.length) {
            Aluno[] novoVetor = new Aluno[alunos.length * 2];
            for (int i = 0; i < alunos.length; i++) {
                novoVetor[i] = alunos[i];
            }
            alunos = novoVetor;
        }
    }


    // Inserir aluno no final do vetor

    public void inserir(Aluno aluno) {
        aumentarCapacidade();
        alunos[tamanho] = aluno;
        tamanho++;
    }


    // Listar todos os alunos

    public void listar() {
        if (tamanho == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (int i = 0; i < tamanho; i++) {
            System.out.println(alunos[i]);
        }
    }


    // Exibir maior nota

    public Aluno maiorNota() {
        if (tamanho == 0) return null;

        Aluno maior = alunos[0];

        for (int i = 1; i < tamanho; i++) {
            if (alunos[i].getNota() > maior.getNota()) {
                maior = alunos[i];
            }
        }

        return maior;
    }


    // Exibir menor nota

    public Aluno menorNota() {
        if (tamanho == 0) return null;

        Aluno menor = alunos[0];

        for (int i = 1; i < tamanho; i++) {
            if (alunos[i].getNota() < menor.getNota()) {
                menor = alunos[i];
            }
        }

        return menor;
    }


    // Calcular média das notas

    public double mediaNotas() {
        if (tamanho == 0) return 0;

        double soma = 0;

        for (int i = 0; i < tamanho; i++) {
            soma += alunos[i].getNota();
        }

        return soma / tamanho;
    }


    // Pesquisar aluno por nome

    public boolean pesquisar(String nome) {
        for (int i = 0; i < tamanho; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }


    // Excluir aluno por nome

    public boolean excluir(String nome) {
        for (int i = 0; i < tamanho; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nome)) {

                // desloca elementos para esquerda
                for (int j = i; j < tamanho - 1; j++) {
                    alunos[j] = alunos[j + 1];
                }

                alunos[tamanho - 1] = null; // limpa última posição
                tamanho--;

                return true;
            }
        }
        return false;
    }


    // Exibir quantidade de alunos

    public int quantidade() {
        return tamanho;
    }
}
