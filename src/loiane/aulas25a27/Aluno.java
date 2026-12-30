package loiane.aulas25a27;

public class Aluno {
    public String nome;
    public String matricula;
    public String curso;
    public String[] disciplinas = new String[3];
    public double[][] notas = new double[3][4];

    public double obterMedia(int idxDisciplina) {
        double soma = 0;
        for (double n : notas[idxDisciplina]) soma += n;
        return soma / notas[idxDisciplina].length;
    }

    public boolean estaAprovado(int idxDisciplina) {
        return obterMedia(idxDisciplina) >= 7.0;
    }
}
