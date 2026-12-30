package loiane.aula36;

public class Aluno {
    private String nome;
    private String matricula;
    private double[] notas;

    public Aluno(String nome, String matricula, double[] notas) {
        this.nome = nome;
        this.matricula = matricula;
        this.notas = notas;
    }

    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }

    public double obterMedia() {
        double soma = 0;
        for (double n : notas) soma += n;
        return notas.length == 0 ? 0.0 : soma / notas.length;
    }

    public boolean estaAprovado() { return obterMedia() >= 7.0; }
}
