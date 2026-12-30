package loiane.aulas28a33;

public class Lampada {
    private String modelo;
    private boolean ligada;

    public Lampada() { this("LED Padrao", false); }
    public Lampada(String modelo, boolean ligada) {
        this.modelo = modelo;
        this.ligada = ligada;
    }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public boolean isLigada() { return ligada; }
    public void ligar() { this.ligada = true; }
    public void desligar() { this.ligada = false; }
}
