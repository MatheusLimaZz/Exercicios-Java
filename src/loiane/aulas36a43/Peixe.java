package loiane.aulas36a43;

public class Peixe extends Animal {
    private String caracteristicas;

    public Peixe(String nome, double comprimentoCm, double velocidadeMs) {
        super(nome, comprimentoCm, 0, "Cinzenta", "Mar", velocidadeMs);
        this.caracteristicas = "Barbatanas e cauda";
    }

    public String getCaracteristicas() { return caracteristicas; }

    @Override
    public String toString() {
        return super.toString() + " | Caracteristicas: " + caracteristicas;
    }
}
