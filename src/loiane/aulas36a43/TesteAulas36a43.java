package loiane.aulas36a43;

public class TesteAulas36a43 {
    public static void main(String[] args) {
        ContaPoupanca cp = new ContaPoupanca("Maria", "101", 1000, 15);
        cp.calcularNovoSaldo(0.05, 15);
        ContaEspecial ce = new ContaEspecial("Joao", "102", 500, 300);
        ce.sacar(700);
        System.out.println(cp);
        System.out.println(ce);

        Contribuinte[] contribs = {
            new PessoaFisica("PF1", 1000, "111"),
            new PessoaFisica("PF2", 2500, "222"),
            new PessoaFisica("PF3", 4000, "333"),
            new PessoaJuridica("PJ1", 10000, "01"),
            new PessoaJuridica("PJ2", 25000, "02"),
            new PessoaJuridica("PJ3", 50000, "03")
        };
        for (Contribuinte c : contribs) System.out.println(c);

        Animal[] zoo = {
            new Animal("Camelo", 150, "Amarelo", "Terra", 2.0),
            new Peixe("Tubarao", 300, 1.5),
            new Mamifero("Urso-do-canada", 180, "Castanho", 0.5, "Mel")
        };
        for (Animal a : zoo) System.out.println(a);
    }
}
