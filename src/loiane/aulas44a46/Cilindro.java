package loiane.aulas44a46;

public class Cilindro extends Figura3D {
    private double raio;
    private double altura;
    public Cilindro(String cor, double raio, double altura) {
        super("Cilindro", cor);
        this.raio = raio;
        this.altura = altura;
    }
    @Override public double calcularArea() { return 2.0 * Math.PI * raio * (raio + altura); }
    @Override public double calcularVolume() { return Math.PI * raio * raio * altura; }
}
