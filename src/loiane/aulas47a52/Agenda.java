package loiane.aulas47a52;

public class Agenda {
    private final Contato[] contatos;
    private int quantidade;

    public Agenda(int capacidade) {
        this.contatos = new Contato[capacidade];
        this.quantidade = 0;
    }

    public void adicionar(Contato c) throws AgendaCheiaException {
        if (quantidade >= contatos.length) {
            throw new AgendaCheiaException();
        }
        contatos[quantidade++] = c;
    }

    public Contato consultarPorNome(String nome) throws ContatoNaoExisteException {
        for (int i = 0; i < quantidade; i++) {
            if (contatos[i].getNome().equalsIgnoreCase(nome)) {
                return contatos[i];
            }
        }
        throw new ContatoNaoExisteException(nome);
    }
}
