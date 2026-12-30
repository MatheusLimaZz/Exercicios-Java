package loiane.aula20;

import java.util.Random;

public class Ex02Linha5Coluna7 {
    public static void main(String[] args) {
        int[][] m = new int[10][10];
        Random rng = new Random(42);

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                m[i][j] = rng.nextInt(10);
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }

        int maiorL5 = m[5][0], menorL5 = m[5][0];
        for (int j = 1; j < 10; j++) {
            if (m[5][j] > maiorL5) maiorL5 = m[5][j];
            if (m[5][j] < menorL5) menorL5 = m[5][j];
        }

        int maiorC7 = m[0][7], menorC7 = m[0][7];
        for (int i = 1; i < 10; i++) {
            if (m[i][7] > maiorC7) maiorC7 = m[i][7];
            if (m[i][7] < menorC7) menorC7 = m[i][7];
        }

        System.out.printf("Linha 5 -> maior: %d, menor: %d%n", maiorL5, menorL5);
        System.out.printf("Coluna 7 -> maior: %d, menor: %d%n", maiorC7, menorC7);
    }
}
