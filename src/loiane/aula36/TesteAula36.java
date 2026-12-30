package loiane.aula36;

public class TesteAula36 {
    public static void main(String[] args) {
        Contato[] contatos = {
            new Contato("Ana", "8591111", "ana@ex.com"),
            new Contato("Bruno", "8592222", "bruno@ex.com"),
            new Contato("Carla", "8593333", "carla@ex.com")
        };
        Agenda agenda = new Agenda("Contatos Pessoais", contatos);
        System.out.print(agenda.obterInfo());

        Professor prof = new Professor("Paulo", "Computacao", "paulo@uece.br");
        Aluno[] alunos = {
            new Aluno("A1", "01", new double[]{8, 8, 9, 7}),
            new Aluno("A2", "02", new double[]{6, 6, 7, 5}),
            new Aluno("A3", "03", new double[]{9, 9, 10, 8}),
            new Aluno("A4", "04", new double[]{7, 7, 7, 7}),
            new Aluno("A5", "05", new double[]{5, 8, 6, 9})
        };
        Curso curso = new Curso("Java Basico", "19h", prof, alunos);
        for (Aluno a : curso.getAlunos()) {
            System.out.printf("%s: media=%.2f (%s)%n", a.getNome(), a.obterMedia(),
                a.estaAprovado() ? "Aprovado" : "Reprovado");
        }
        System.out.printf("Media da turma: %.2f%n", curso.obterMediaTurma());
    }
}
