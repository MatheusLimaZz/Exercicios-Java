package loiane.aulas44a46;

public class TesteAulas44a46 {
    public static void main(String[] args) {
        FiguraGeometrica[] figuras = {
            new Circulo("Azul", 2.0),
            new Quadrado("Verde", 3.0),
            new Triangulo("Amarelo", 4.0, 5.0),
            new Cubo("Vermelho", 3.0),
            new Cilindro("Branco", 2.0, 4.0),
            new Piramide("Cinza", 3.0, 2.0, 4.0, 4, new Quadrado("Cinza", 2.0))
        };

        for (FiguraGeometrica f : figuras) {
            System.out.print(f.getNome() + " (" + f.getCor() + ")");
            if (f instanceof Figura2D) {
                Figura2D f2 = (Figura2D) f;
                System.out.printf(" -> area=%.2f%n", f2.calcularArea());
            } else if (f instanceof Figura3D) {
                Figura3D f3 = (Figura3D) f;
                System.out.printf(" -> area=%.2f | volume=%.2f%n", f3.calcularArea(), f3.calcularVolume());
            }
        }
    }
}
