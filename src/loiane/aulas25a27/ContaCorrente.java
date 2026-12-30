package loiane.aulas25a27;

public class ContaCorrente {
    public String numero;
    public double saldo;
    public boolean especial;
    public double limiteEspecial;

    public boolean sacar(double valor) {
        if (valor <= 0) return false;
        double disponivel = especial ? saldo + limiteEspecial : saldo;
        if (valor <= disponivel) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public double consultarSaldo() { return saldo; }
    public boolean estaUsandoChequeEspecial() { return saldo < 0; }
}
