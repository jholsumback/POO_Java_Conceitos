public class Aluno extends Pessoa {
    private int matricula;
    private String curso;

    // Construtor
    public Aluno(String nome, int matricula, String curso) {
        super(nome);
        this.matricula = matricula;
        this.curso = curso;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    // Sobescrita do método apresentar
    @Override
    public String apresentar() {
        return "Oi! meu nome é " + getNome() + ", minha matrícula é " + matricula + " e curso de " + curso + ".";
    }

    // Implementação do método da interface Avaliado
    public String avaliarDesempenho() {
        return "O aluno " + getNome() + " está com um desempenho excelente.";
    }

}
