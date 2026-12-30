package loiane.aulas47a52;

public class AgendaCheiaException extends Exception {
    private static final long serialVersionUID = 1L;
    public AgendaCheiaException() {
        super("A agenda ja esta cheia.");
    }
}
