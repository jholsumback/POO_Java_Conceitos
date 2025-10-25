public class Professor extends Pessoa {
    private String disciplina;

    public Professor(String nome, String disciplina) {
        super(nome);
        this.disciplina = disciplina;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    // Sobrescrita do método apresentar
    @Override
    public String apresentar() {
        return "Oi! meu nome é " + getNome() + " e eu ministro a disciplina de " + disciplina + ".";
    }

}
