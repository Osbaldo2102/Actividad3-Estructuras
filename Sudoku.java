/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sudoku;
import java.util.Random;
/**
 *
 * @author osbaldorubiomorales
 */
public class Sudoku {

    private static final int N = 9;
    private static final Random random = new Random();

    // Resolver el Sudoku con backtracking
    public static boolean solveSudoku(int[][] board) {
        for (int row = 0; row < N; row++) {
            for (int col = 0; col < N; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (isSafe(board, row, col, num)) {
                            board[row][col] = num;
                            if (solveSudoku(board)) {
                                return true;
                            }
                            board[row][col] = 0; // retroceso
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    // Verificar si es seguro colocar un número
    private static boolean isSafe(int[][] board, int row, int col, int num) {
        for (int x = 0; x < N; x++) {
            if (board[row][x] == num || board[x][col] == num) return false;
        }
        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i + startRow][j + startCol] == num) return false;
            }
        }
        return true;
    }

    // Generar un Sudoku completo (solución válida)
    private static void fillDiagonalBlocks(int[][] board) {
        for (int i = 0; i < N; i += 3) {
            fillBlock(board, i, i);
        }
    }

    // Llenar un bloque 3x3 con números aleatorios sin repetir
    private static void fillBlock(int[][] board, int row, int col) {
        int[] nums = {1,2,3,4,5,6,7,8,9};
        shuffle(nums);
        int idx = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[row + i][col + j] = nums[idx++];
            }
        }
    }

    // Algoritmo de Fisher-Yates para mezclar
    private static void shuffle(int[] array) {
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    // Generar un tablero de Sudoku aleatorio con huecos
    public static int[][] generateSudoku(int emptyCells) {
        int[][] board = new int[N][N];

        // 1. Llenar bloques diagonales
        fillDiagonalBlocks(board);

        // 2. Resolver para obtener tablero completo válido
        solveSudoku(board);

        // 3. Quitar celdas al azar
        for (int k = 0; k < emptyCells; k++) {
            int i = random.nextInt(N);
            int j = random.nextInt(N);
            board[i][j] = 0;
        }
        return board;
    }

    // Imprimir tablero con formato Sudoku
    public static void printBoard(int[][] board) {
        for (int r = 0; r < N; r++) {
            if (r % 3 == 0 && r != 0) {
                System.out.println("------+-------+------");
            }
            for (int d = 0; d < N; d++) {
                if (d % 3 == 0 && d != 0) {
                    System.out.print("| ");
                }
                System.out.print(board[r][d] == 0 ? ". " : board[r][d] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Generar un Sudoku aleatorio con 40 celdas vacías
        int[][] board = generateSudoku(40);

        System.out.println("Sudoku generado aleatoriamente:");
        printBoard(board);

        if (solveSudoku(board)) {
            System.out.println("Sudoku resuelto:");
            printBoard(board);
        } else {
            System.out.println("No se pudo resolver el Sudoku.");
        }
    }
}
    
    

