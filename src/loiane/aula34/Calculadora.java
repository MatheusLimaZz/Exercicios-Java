package loiane.aula34;

public class Calculadora {
    public static double somar(double a, double b) { return a + b; }
    public static double subtrair(double a, double b) { return a - b; }
    public static double multiplicar(double a, double b) { return a * b; }
    public static double dividir(double a, double b) {
        if (b == 0.0) throw new ArithmeticException("Divisao por zero");
        return a / b;
    }
    public static double potencia(double base, int exp) { return Math.pow(base, exp); }
    public static long fatorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n deve ser >= 0");
        long total = 1;
        for (int i = 2; i <= n; i++) total *= i;
        return total;
    }
}
