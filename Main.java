public class Main {
    public static void main(String[] args) {
        // Criação dos objetos
        Aluno aluno = new Aluno("Jhonatan Sumback da Silva", 252735605, "Análise e desenvolvimento de Sistemas");

        // Exibe apresentação
        System.out.println(aluno.apresentar());

        // Exibe resultado da interface avaliado
        System.out.println(aluno.avaliarDesempenho());
    }
}
