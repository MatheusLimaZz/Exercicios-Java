package loiane.aulas47a52;

public class Contato {
    private static int contador = 0;
    private final int id;
    private String nome;
    private String telefone;

    public Contato(String nome, String telefone) {
        this.id = ++contador;
        this.nome = nome;
        this.telefone = telefone;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }

    @Override
    public String toString() {
        return String.format("[%d] %s - %s", id, nome, telefone);
    }
}
