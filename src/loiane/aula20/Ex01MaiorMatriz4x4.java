package loiane.aula20;

import java.util.Random;

public class Ex01MaiorMatriz4x4 {
    public static void main(String[] args) {
        int[][] m = new int[4][4];
        Random rng = new Random(42);
        int maior = -1;
        int linMaior = 0;
        int colMaior = 0;

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = rng.nextInt(10);
                if (m[i][j] > maior) {
                    maior = m[i][j];
                    linMaior = i;
                    colMaior = j;
                }
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
        System.out.printf("Maior valor: %d na posicao (%d, %d)%n", maior, linMaior, colMaior);
    }
}
