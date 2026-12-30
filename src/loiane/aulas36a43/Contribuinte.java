package loiane.aulas36a43;

public abstract class Contribuinte {
    private String nome;
    private double rendaBruta;

    public Contribuinte(String nome, double rendaBruta) {
        this.nome = nome;
        this.rendaBruta = rendaBruta;
    }

    public String getNome() { return nome; }
    public double getRendaBruta() { return rendaBruta; }
    public abstract double calcularImposto();

    @Override
    public String toString() {
        return String.format("%s | Renda: R$%.2f | Imposto: R$%.2f", nome, rendaBruta, calcularImposto());
    }
}
