package loiane.aula35;

public class Recursividade {
    public static long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n deve ser >= 0");
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int somatorio(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return n + somatorio(n - 1);
    }
}
