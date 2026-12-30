package loiane.aulas36a43;

public class ContaPoupanca extends ContaBancaria {
    private int diaRendimento;

    public ContaPoupanca(String nomeCliente, String numConta, double saldo, int diaRendimento) {
        super(nomeCliente, numConta, saldo);
        this.diaRendimento = diaRendimento;
    }

    public int getDiaRendimento() { return diaRendimento; }

    public boolean calcularNovoSaldo(double taxaRendimento, int diaAtual) {
        if (diaAtual == diaRendimento && taxaRendimento > 0) {
            setSaldo(getSaldo() + getSaldo() * taxaRendimento);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + " [Poupanca dia=" + diaRendimento + "]";
    }
}
