package loiane.aulas47a52;

public class ContatoNaoExisteException extends Exception {
    private static final long serialVersionUID = 1L;
    public ContatoNaoExisteException(String nome) {
        super("Contato '" + nome + "' nao existe na agenda.");
    }
}
