package loiane.aula34;

public class TesteAula34 {
    public static void main(String[] args) {
        Contador.zerar();
        new Contador();
        new Contador();
        Contador.incrementar();
        System.out.println("Contador: " + Contador.obterValor());
        System.out.println("5! = " + Calculadora.fatorial(5));
        System.out.println("2 m2 em pes2 = " + ConversaoDeUnidadesDeArea.metroQuadradoParaPeQuadrado(2));
        System.out.println("2 gal em litros = " + ConversaoDeUnidadesDeVolume.galaoAmericanoParaLitro(2));
        System.out.println("1 ano em dias = " + ConversaoDeUnidadesDeTempo.anoParaDia(1));
    }
}
