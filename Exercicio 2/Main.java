public class Main {
    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("Ana Rita", 18, "Senai123");
        Aluno aluno2 = new Aluno("Caio Vinicius", 0, "Senai456");

        System.out.println("Dados dos Alunos");
        aluno1.exibirDados();
        aluno2.exibirDados();

        System.out.println("\nVerificando idades:");
        aluno1.checarIdade();
        aluno2.checarIdade();

        aluno1.nome = "Ana Ritta";
        aluno1.matricula = "Senai123";

        System.out.println("\nApós Atualização");
        aluno1.exibirDados();

        System.out.println("Idade atual: " + aluno1.getIdade());
    }
}
