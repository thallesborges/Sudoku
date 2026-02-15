import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

    public static boolean existeNaLinha(int[][] matriz, int linha, int numero) {
        for (int coluna = 0; coluna < 9; coluna++) {
            if (matriz[linha][coluna] == numero) {
                return true;
            }
        }
        return false;
    }

    public static boolean existeNaColuna(int[][] matriz, int coluna, int numero) {
        for (int linha = 0; linha < 9; linha++) {
            if (matriz[linha][coluna] == numero) {
                return true;
            }
        }
        return false;
    }

    public static boolean existeNoBloco(int[][] matriz, int linha, int coluna, int numero) {
        int inicioLinha = (linha / 3) * 3;
        int inicioColuna = (coluna / 3) * 3;

        for (int i = inicioLinha; i < inicioLinha + 3; i++) {
            for (int j = inicioColuna; j < inicioColuna + 3; j++) {

                if (matriz[i][j] == numero) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean podeInserir(int[][] matriz, int linha, int coluna, int numero) {
        return !existeNaLinha(matriz, linha, numero)
                && !existeNaColuna(matriz, coluna, numero)
                && !existeNoBloco(matriz, linha, coluna, numero);
    }

    public static boolean resolver(int[][] matriz) {
        for (int linha = 0; linha < 9; linha++) {
            for (int coluna = 0; coluna < 9; coluna++) {
                if (matriz[linha][coluna] == 0) {

                    List<Integer> numeros = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
                    Collections.shuffle(numeros);

                    for (int numero : numeros) {
                        if (podeInserir(matriz, linha, coluna, numero)) {
                            matriz[linha][coluna] = numero;

                            if (resolver(matriz)) {
                                return true;
                            }

                            matriz[linha][coluna] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static void imprimir(int[][] matriz) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] sudoku = new int[9][9];

        if (resolver(sudoku)) {
            imprimir(sudoku);
        } else {
            System.out.println("# Erro! Não foi possível gerar o Sudoku.");
        }
    }
}