public class Pessoa {
    private String nome;

    public Pessoa(String nome) {
        this.nome = nome;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método que será sobrescrito
    public String apresentar() {
        return "Oi! meu nome é " + nome + ".";
    }

}
