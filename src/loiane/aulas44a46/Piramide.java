package loiane.aulas44a46;

public class Piramide extends Figura3D {
    private double altura;
    private double arestaBase;
    private double apotema;
    private int numPoliBase;
    private Figura2D base;

    public Piramide(String cor, double altura, double arestaBase, double apotema, int numPoliBase, Figura2D base) {
        super("Piramide", cor);
        this.altura = altura;
        this.arestaBase = arestaBase;
        this.apotema = apotema;
        this.numPoliBase = numPoliBase;
        this.base = base;
    }

    @Override
    public double calcularArea() {
        return numPoliBase * ((arestaBase * apotema) / 2.0) + base.calcularArea();
    }

    @Override
    public double calcularVolume() {
        return (base.calcularArea() * altura) / 3.0;
    }
}
