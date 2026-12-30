package loiane.aulas44a46;

public class Quadrado extends Figura2D {
    private double lado;
    public Quadrado(String cor, double lado) { super("Quadrado", cor); this.lado = lado; }
    @Override public double calcularArea() { return lado * lado; }
}
