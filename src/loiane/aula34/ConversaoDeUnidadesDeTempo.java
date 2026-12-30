package loiane.aula34;

public class ConversaoDeUnidadesDeTempo {
    public static double minutoParaSegundo(double min) { return min * 60.0; }
    public static double horaParaMinuto(double h) { return h * 60.0; }
    public static double diaParaHora(double d) { return d * 24.0; }
    public static double semanaParaDia(double sem) { return sem * 7.0; }
    public static double mesParaDia(double mes) { return mes * 30.0; }
    public static double anoParaDia(double ano) { return ano * 365.25; }
}
