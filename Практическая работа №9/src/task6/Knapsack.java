package task6;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Приборы в контейнере: жадный алгоритм и DP 0/1-рюкзак.
 * Ввод: n W, затем n строк "расход польза". Индексы с нуля.
 * Вывод: две строки "расход польза индексы" — жадный, затем DP.
 *
 * Жадный: сортировка по убыванию польза/расход (при равенстве — меньший
 *   расход, затем индекс), берём объект, если помещается.
 *   Время O(n log n), память O(n).
 * DP: dp[i][w] — максимум пользы на первых i объектах при расходе не более w.
 *   dp[i][w] = max(dp[i-1][w], dp[i-1][w - cost] + benefit).
 *   Время O(n * W), память O(n * W) (таблица нужна, чтобы восстановить индексы).
 */
public class Knapsack {

    static int n;
    static int[] cost;
    static int[] benefit;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int W = sc.nextInt();
        cost = new int[n];
        benefit = new int[n];
        for (int i = 0; i < n; i++) {
            cost[i] = sc.nextInt();
            benefit[i] = sc.nextInt();
        }
        greedy(W);
        dynamic(W);
    }

    static void greedy(int W) {
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> {
            long left = (long) benefit[a] * cost[b];   // сравнение отношений без деления
            long right = (long) benefit[b] * cost[a];
            if (left != right) return left > right ? -1 : 1;
            if (cost[a] != cost[b]) return cost[a] - cost[b];
            return a - b;
        });

        boolean[] taken = new boolean[n];
        int totalCost = 0;
        int totalBenefit = 0;
        for (int k = 0; k < n; k++) {
            int i = order[k];
            if (totalCost + cost[i] <= W) {
                taken[i] = true;
                totalCost += cost[i];
                totalBenefit += benefit[i];
            }
        }
        print(totalCost, totalBenefit, taken);
    }

    static void dynamic(int W) {
        int[][] dp = new int[n + 1][W + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i - 1][w];                       // не берём объект i-1
                if (w >= cost[i - 1]) {                         // берём, если помещается
                    int withItem = dp[i - 1][w - cost[i - 1]] + benefit[i - 1];
                    if (withItem > dp[i][w]) dp[i][w] = withItem;
                }
            }
        }

        // Восстановление: идём с конца; если значение изменилось — объект взят
        boolean[] taken = new boolean[n];
        int w = W;
        int totalCost = 0;
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                taken[i - 1] = true;
                w -= cost[i - 1];
                totalCost += cost[i - 1];
            }
        }
        print(totalCost, dp[n][W], taken);
    }

    static void print(int totalCost, int totalBenefit, boolean[] taken) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (taken[i]) {
                if (sb.length() > 0) sb.append(" ");
                sb.append(i);
            }
        }
        System.out.println(totalCost + " " + totalBenefit + " " + sb);
    }
}
