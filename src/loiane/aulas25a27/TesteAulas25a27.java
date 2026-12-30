package loiane.aulas25a27;

public class TesteAulas25a27 {
    public static void main(String[] args) {
        Lampada l = new Lampada();
        l.ligar();
        System.out.println("Lampada: " + l.mostrarEstado());

        ContaCorrente cc = new ContaCorrente();
        cc.numero = "001";
        cc.saldo = 100;
        cc.especial = true;
        cc.limiteEspecial = 200;
        cc.sacar(250);
        System.out.printf("Saldo=%.2f | Cheque especial=%b%n", cc.consultarSaldo(), cc.estaUsandoChequeEspecial());

        Aluno a = new Aluno();
        a.nome = "Joao";
        a.disciplinas[0] = "POO";
        a.notas[0] = new double[]{8, 7, 9, 8};
        System.out.printf("Aluno %s em %s aprovado=%b%n", a.nome, a.disciplinas[0], a.estaAprovado(0));
    }
}
