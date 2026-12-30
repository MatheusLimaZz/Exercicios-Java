package loiane.aulas44a46;

public class Circulo extends Figura2D {
    private double raio;
    public Circulo(String cor, double raio) { super("Circulo", cor); this.raio = raio; }
    @Override public double calcularArea() { return Math.PI * raio * raio; }
}
