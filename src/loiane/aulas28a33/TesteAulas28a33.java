package loiane.aulas28a33;

public class TesteAulas28a33 {
    public static void main(String[] args) {
        Lampada l = new Lampada("Philips", false);
        l.ligar();
        ContaCorrente cc = new ContaCorrente("999", 500, true, 300);
        cc.sacar(700);
        JogoDaVelha jv = new JogoDaVelha();
        jv.jogar(0, 0, 'X');
        jv.jogar(0, 1, 'X');
        jv.jogar(0, 2, 'X');
        System.out.printf("Lampada=%b | Saldo=%.2f | VenceuX=%b%n",
            l.isLigada(), cc.getSaldo(), jv.verificarGanhador('X'));
    }
}
