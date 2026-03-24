import java.util.*;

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
        List<Integer> numeros = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
        for (int linha = 0; linha < 9; linha++) {
            for (int coluna = 0; coluna < 9; coluna++) {
                if (matriz[linha][coluna] == 0) {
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

    public static void removerCelulas(int[][] matriz, int quantidadeRemover) {
        Random random = new Random();
        int removidas = 0;

        while (removidas < quantidadeRemover) {
            int linha = random.nextInt(9);
            int coluna = random.nextInt(9);

            if (matriz[linha][coluna] != 0) {
                matriz[linha][coluna] = 0;
                removidas++;
            }
        }
    }

    static int contador = 0;
    public static void contarSolucoes(int[][] matriz) {
        if (contador >= 2) return;

        for (int linha = 0; linha < 9; linha++) {
            for (int coluna = 0; coluna < 9; coluna++) {
                if (matriz[linha][coluna] == 0) {

                    for (int numero = 1; numero <= 9; numero++) {
                        if (podeInserir(matriz, linha, coluna, numero)) {
                            matriz[linha][coluna] = numero;
                            contarSolucoes(matriz);
                            matriz[linha][coluna] = 0;
                        }
                    }
                    return;
                }
            }
        }

        contador++;
    }

    public static int[][] copiarMatriz(int[][] original) {
        int[][] copia = new int[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                copia[i][j] = original[i][j];
            }
        }
        return copia;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[][] sudoku = new int[9][9];

        System.out.println("📝 Sudoku Master 📝");
        System.out.println("🔸 Escolha a dificuldade do Sudoku: ");
        System.out.println("1. Fácil");
        System.out.println("2. Médio");
        System.out.println("3. Difícil");
        System.out.print("🔹 Opção: ");

        int opcao = Integer.parseInt(sc.nextLine());
        int quantidadeRemover = 0;
        if (opcao == 1) {
            quantidadeRemover = random.nextInt(10) + 30;
        } else if (opcao == 2) {
            quantidadeRemover = random.nextInt(10) + 40;
        } else {
            quantidadeRemover = random.nextInt(10) + 50;
        }
        System.out.println("## Células removidas: " + quantidadeRemover);

        boolean sucesso = false;
        int tentativas = 0;

        while (!sucesso && tentativas < 100) { // Limite de tentativas para evitar loop infinito
            tentativas++;

            // Limpa a matriz para nova tentativa
            sudoku = new int[9][9];

            // Gera o Sudoku completo
            if (resolver(sudoku)) {
                // Faz uma cópia do Sudoku completo
                int[][] sudokuCompleto = copiarMatriz(sudoku);

                // Remove as células
                removerCelulas(sudoku, quantidadeRemover);

                // Reseta o contador e verifica se tem solução única
                contador = 0;
                int[][] copia = copiarMatriz(sudoku);
                contarSolucoes(copia);

                if (contador == 1) {
                    sucesso = true;
                    System.out.println("✅ Sudoku gerado com solução única! (Tentativa " + tentativas + ")");
                } else {
                    System.out.println("❌ Tentativa " + tentativas + " não teve solução única. Tentando novamente...");
                }
            }
        }

        if (sucesso) {
            imprimir(sudoku);
        } else {
            System.out.println("# Erro! Não foi possível gerar o Sudoku após " + tentativas + " tentativas.");
        }
    }
}