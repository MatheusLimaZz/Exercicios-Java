package loiane.aulas25a27;

public class Lampada {
    public String modelo;
    public boolean ligada;

    public void ligar() { ligada = true; }
    public void desligar() { ligada = false; }
    public String mostrarEstado() { return ligada ? "Ligada" : "Desligada"; }
}
