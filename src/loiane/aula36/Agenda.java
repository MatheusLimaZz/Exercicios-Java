package loiane.aula36;

public class Agenda {
    private String nome;
    private Contato[] contatos;

    public Agenda(String nome, Contato[] contatos) {
        this.nome = nome;
        this.contatos = contatos;
    }

    public String getNome() { return nome; }
    public Contato[] getContatos() { return contatos; }

    public String obterInfo() {
        StringBuilder sb = new StringBuilder("Agenda: ").append(nome).append("\n");
        if (contatos != null) {
            for (Contato c : contatos) {
                if (c != null) sb.append(" - ").append(c.obterInfo()).append("\n");
            }
        }
        return sb.toString();
    }
}
