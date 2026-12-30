package loiane.aula20;

import java.util.Scanner;

public class Ex06JogoDaVelha {
    private static boolean venceu(char[][] t, char s) {
        for (int i = 0; i < 3; i++) {
            if (t[i][0] == s && t[i][1] == s && t[i][2] == s) return true;
            if (t[0][i] == s && t[1][i] == s && t[2][i] == s) return true;
        }
        return (t[0][0] == s && t[1][1] == s && t[2][2] == s)
            || (t[0][2] == s && t[1][1] == s && t[2][0] == s);
    }

    private static void imprimir(char[][] t) {
        for (int i = 0; i < 3; i++) {
            System.out.printf(" %c | %c | %c %n", t[i][0], t[i][1], t[i][2]);
            if (i < 2) System.out.println("---+---+---");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tab = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
        int jogadas = 0;

        while (jogadas < 9) {
            char sinal = (jogadas % 2 == 0) ? 'X' : 'O';
            int jogador = (jogadas % 2 == 0) ? 1 : 2;
            imprimir(tab);
            System.out.printf("Jogador %d (%c) - linha (1-3) e coluna (1-3): ", jogador, sinal);
            if (!sc.hasNextInt()) return;
            int l = sc.nextInt() - 1;
            if (!sc.hasNextInt()) return;
            int c = sc.nextInt() - 1;

            if (l < 0 || l > 2 || c < 0 || c > 2 || tab[l][c] != ' ') {
                System.out.println("Jogada invalida, tente novamente.");
                continue;
            }
            tab[l][c] = sinal;
            jogadas++;

            if (venceu(tab, sinal)) {
                imprimir(tab);
                System.out.printf("Jogador %d (%c) venceu!%n", jogador, sinal);
                return;
            }
        }
        imprimir(tab);
        System.out.println("Empate!");
    }
}
