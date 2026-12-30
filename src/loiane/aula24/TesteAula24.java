package loiane.aula24;

import java.time.LocalDate;

public class TesteAula24 {
    public static void main(String[] args) {
        Lampada l = new Lampada();
        l.modelo = "LED A60";
        l.potenciaWatts = 9;
        l.preco = 12.90;

        LivroDeLivraria lv = new LivroDeLivraria();
        lv.nome = "Java Efetivo";
        lv.autor = "Joshua Bloch";
        lv.preco = 120.0;

        LivroDeBiblioteca lb = new LivroDeBiblioteca();
        lb.nome = "Algoritmos";
        lb.emprestado = true;
        lb.dataEntrega = LocalDate.now().plusDays(7);
        lb.emprestadoA = "Maria";

        ContaCorrente cc = new ContaCorrente();
        cc.numero = "12345-6";
        cc.saldo = 500.0;
        cc.especial = true;
        cc.limiteEspecial = 1000.0;

        Contato c = new Contato();
        c.nome = "Ana";
        c.telefones = new String[]{"85999990000"};

        System.out.printf("Lampada=%s | Livraria=%s | Biblioteca=%s | Conta=%s | Contato=%s%n",
            l.modelo, lv.nome, lb.nome, cc.numero, c.nome);
    }
}
