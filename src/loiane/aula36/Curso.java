package loiane.aula36;

public class Curso {
    private String nome;
    private String horario;
    private Professor professor;
    private Aluno[] alunos;

    public Curso(String nome, String horario, Professor professor, Aluno[] alunos) {
        this.nome = nome;
        this.horario = horario;
        this.professor = professor;
        this.alunos = alunos;
    }

    public String getNome() { return nome; }
    public String getHorario() { return horario; }
    public Professor getProfessor() { return professor; }
    public Aluno[] getAlunos() { return alunos; }

    public double obterMediaTurma() {
        if (alunos == null || alunos.length == 0) return 0.0;
        double soma = 0;
        for (Aluno a : alunos) soma += a.obterMedia();
        return soma / alunos.length;
    }
}
