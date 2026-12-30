package loiane.aulas36a43;

public class ContaBancaria {
    private String nomeCliente;
    private String numConta;
    private double saldo;

    public ContaBancaria(String nomeCliente, String numConta, double saldo) {
        this.nomeCliente = nomeCliente;
        this.numConta = numConta;
        this.saldo = saldo;
    }

    public String getNomeCliente() { return nomeCliente; }
    public String getNumConta() { return numConta; }
    public double getSaldo() { return saldo; }
    protected void setSaldo(double saldo) { this.saldo = saldo; }

    public boolean sacar(double valor) {
        if (valor > 0 && saldo - valor >= 0) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    @Override
    public String toString() {
        return String.format("Conta[%s, cliente=%s, saldo=R$%.2f]", numConta, nomeCliente, saldo);
    }
}
