package loiane.aulas44a46;

public class Cubo extends Figura3D {
    private double lado;
    public Cubo(String cor, double lado) { super("Cubo", cor); this.lado = lado; }
    @Override public double calcularArea() { return 6.0 * lado * lado; }
    @Override public double calcularVolume() { return lado * lado * lado; }
}
