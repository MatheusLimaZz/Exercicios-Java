package loiane.aulas36a43;

public class Animal {
    private String nome;
    private double comprimentoCm;
    private int patas;
    private String cor;
    private String ambiente;
    private double velocidadeMs;

    public Animal(String nome, double comprimentoCm, int patas, String cor, String ambiente, double velocidadeMs) {
        this.nome = nome;
        this.comprimentoCm = comprimentoCm;
        this.patas = patas;
        this.cor = cor;
        this.ambiente = ambiente;
        this.velocidadeMs = velocidadeMs;
    }

    public Animal(String nome, double comprimentoCm, String cor, String ambiente, double velocidadeMs) {
        this(nome, comprimentoCm, 4, cor, ambiente, velocidadeMs);
    }

    public String getNome() { return nome; }
    public double getComprimentoCm() { return comprimentoCm; }
    public int getPatas() { return patas; }
    public String getCor() { return cor; }
    public String getAmbiente() { return ambiente; }
    public double getVelocidadeMs() { return velocidadeMs; }

    @Override
    public String toString() {
        return String.format("Animal: %s | Comp: %.1f cm | Patas: %d | Cor: %s | Ambiente: %s | Vel: %.1f m/s",
            nome, comprimentoCm, patas, cor, ambiente, velocidadeMs);
    }
}
