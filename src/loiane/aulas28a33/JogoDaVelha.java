package loiane.aulas28a33;

public class JogoDaVelha {
    private final char[][] tabuleiro;
    private int jogada;

    public JogoDaVelha() {
        this.tabuleiro = new char[][]{{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
        this.jogada = 1;
    }

    public boolean jogar(int linha, int coluna, char sinal) {
        if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2 || tabuleiro[linha][coluna] != ' ') {
            return false;
        }
        tabuleiro[linha][coluna] = sinal;
        jogada++;
        return true;
    }

    public boolean verificarGanhador(char s) {
        for (int i = 0; i < 3; i++) {
            if (tabuleiro[i][0] == s && tabuleiro[i][1] == s && tabuleiro[i][2] == s) return true;
            if (tabuleiro[0][i] == s && tabuleiro[1][i] == s && tabuleiro[2][i] == s) return true;
        }
        return (tabuleiro[0][0] == s && tabuleiro[1][1] == s && tabuleiro[2][2] == s)
            || (tabuleiro[0][2] == s && tabuleiro[1][1] == s && tabuleiro[2][0] == s);
    }

    public int getJogada() { return jogada; }
}
