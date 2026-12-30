package loiane.aula20;

import java.util.Scanner;

public class Ex03Matriz3x3ParesImpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        int pares = 0;
        int impares = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (!sc.hasNextInt()) {
                    return;
                }
                m[i][j] = sc.nextInt();
                if (m[i][j] % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }
        }

        for (int[] row : m) {
            for (int v : row) {
                System.out.print(v + " ");
            }
            System.out.println();
        }
        System.out.printf("Pares: %d | Impares: %d%n", pares, impares);
    }
}
