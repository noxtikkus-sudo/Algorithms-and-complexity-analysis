package task5;

import java.util.Scanner;

/**
 * Количество маршрутов робота от левой верхней клетки до правой нижней.
 * Ходить можно только вправо и вниз, '#' — препятствие.
 *
 * Состояние: dp[i][j] — число способов дойти до клетки (i, j).
 * Начало: dp[0][0] = 1 (старт свободен).
 * Переход: если клетка свободна, dp[i][j] = dp[i-1][j] + dp[i][j-1]
 *          (пришли сверху или слева); если там '#', dp[i][j] = 0.
 * Время: O(rows * cols). Память: O(rows * cols).
 */
public class RobotPaths {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        String[] map = new String[rows];
        for (int i = 0; i < rows; i++) {
            map[i] = sc.next();
        }

        long[][] dp = new long[rows][cols];
        dp[0][0] = 1;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (map[i].charAt(j) == '#') {
                    dp[i][j] = 0;
                } else if (i != 0 || j != 0) {
                    long fromTop = 0;
                    long fromLeft = 0;
                    if (i > 0) fromTop = dp[i - 1][j];
                    if (j > 0) fromLeft = dp[i][j - 1];
                    dp[i][j] = fromTop + fromLeft;
                }
            }
        }

        System.out.println(dp[rows - 1][cols - 1]);
    }
}
