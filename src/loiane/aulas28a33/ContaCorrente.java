package loiane.aulas28a33;

public class ContaCorrente {
    private String numero;
    private double saldo;
    private boolean especial;
    private double limiteEspecial;

    public ContaCorrente(String numero) { this(numero, 0.0, false, 0.0); }
    public ContaCorrente(String numero, double saldo, boolean especial, double limiteEspecial) {
        this.numero = numero;
        this.saldo = saldo;
        this.especial = especial;
        this.limiteEspecial = limiteEspecial;
    }

    public String getNumero() { return numero; }
    public double getSaldo() { return saldo; }
    public boolean isEspecial() { return especial; }
    public double getLimiteEspecial() { return limiteEspecial; }
    public void setLimiteEspecial(double limiteEspecial) { this.limiteEspecial = limiteEspecial; }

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

    public boolean estaUsandoChequeEspecial() { return saldo < 0; }
}
