package loiane.aulas36a43;

public class Mamifero extends Animal {
    private String alimento;

    public Mamifero(String nome, double comprimentoCm, String cor, double velocidadeMs, String alimento) {
        super(nome, comprimentoCm, 4, cor, "Terra", velocidadeMs);
        this.alimento = alimento;
    }

    public String getAlimento() { return alimento; }

    @Override
    public String toString() {
        return super.toString() + " | Alimento: " + alimento;
    }
}
