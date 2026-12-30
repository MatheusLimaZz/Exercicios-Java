package loiane.aulas36a43;

public class PessoaJuridica extends Contribuinte {
    private String cnpj;

    public PessoaJuridica(String nome, double rendaBruta, String cnpj) {
        super(nome, rendaBruta);
        this.cnpj = cnpj;
    }

    public String getCnpj() { return cnpj; }

    @Override
    public double calcularImposto() {
        return getRendaBruta() * 0.10;
    }
}
