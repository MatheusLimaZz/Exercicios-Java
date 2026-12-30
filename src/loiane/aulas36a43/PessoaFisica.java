package loiane.aulas36a43;

public class PessoaFisica extends Contribuinte {
    private String cpf;

    public PessoaFisica(String nome, double rendaBruta, String cpf) {
        super(nome, rendaBruta);
        this.cpf = cpf;
    }

    public String getCpf() { return cpf; }

    @Override
    public double calcularImposto() {
        double r = getRendaBruta();
        if (r <= 1400.0) return 0.0;
        if (r <= 2100.0) return r * 0.10 - 100.0;
        if (r <= 2800.0) return r * 0.15 - 270.0;
        if (r <= 3600.0) return r * 0.25 - 500.0;
        return r * 0.30 - 700.0;
    }
}
