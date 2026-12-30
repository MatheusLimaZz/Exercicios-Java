package loiane.aulas36a43;

public class ContaEspecial extends ContaBancaria {
    private double limite;

    public ContaEspecial(String nomeCliente, String numConta, double saldo, double limite) {
        super(nomeCliente, numConta, saldo);
        this.limite = limite;
    }

    public double getLimite() { return limite; }

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && (getSaldo() + limite) - valor >= 0) {
            setSaldo(getSaldo() - valor);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [Especial limite=R$%.2f]", limite);
    }
}
