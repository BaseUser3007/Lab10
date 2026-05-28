package Timus;

import java.util.Scanner;

public class task_1319 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextInt()) return;
        int n = in.nextInt();

        int[][] grid = new int[n][n];
        int current = 1;

        int startRow = 0;
        int startCol = n - 1;

        int iterations = 1;       // Количество итераций (длина текущей диагонали)
        boolean decrease = false;  // Булевый флаг для уменьшения количества итераций

        while (current <= n * n) {
            int row = startRow;
            int col = startCol;

            for (int i = 0; i < iterations; i++) {
                grid[row][col] = current++;
                row++;
                col++;
            }

            if (iterations == n) {
                decrease = true;
            }

            if (!decrease) {
                iterations++;
                startCol--;
            } else {
                iterations--;
                startRow++;
            }
        }

        // Вывод готовой таблицы
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + (j == n - 1 ? "" : " "));
            }
            System.out.println();
        }
    }
}
