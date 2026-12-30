package loiane.aulas28a33;

public class Aluno {
    private String nome;
    private String matricula;
    private String curso;
    private String[] disciplinas;
    private double[][] notas;

    public Aluno(String nome, String matricula, String curso) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.disciplinas = new String[3];
        this.notas = new double[3][4];
    }

    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
    public String getCurso() { return curso; }
    public void setDisciplina(int pos, String nomeDisciplina) { disciplinas[pos] = nomeDisciplina; }
    public String getDisciplina(int pos) { return disciplinas[pos]; }
    public void setNota(int posDisciplina, int posNota, double valor) { notas[posDisciplina][posNota] = valor; }

    public double obterMedia(int posDisciplina) {
        double soma = 0;
        for (double n : notas[posDisciplina]) soma += n;
        return soma / notas[posDisciplina].length;
    }

    public boolean verificarAprovado(int posDisciplina) {
        return obterMedia(posDisciplina) >= 7.0;
    }
}
