package task4;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Три жадные стратегии: меньший расход, большая польза, польза/расход.
 * Формат ввода: n W, затем n строк "расход польза". Индексы с нуля.
 * Вывод для каждого правила: общий расход, польза, индексы.
 */
public class GreedyStrategies {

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

        // 1. Меньший расход; при равенстве — меньший индекс
        Integer[] byCost = makeOrder();
        Arrays.sort(byCost, (a, b) -> {
            if (cost[a] != cost[b]) return cost[a] - cost[b];
            return a - b;
        });
        solve(byCost, W);

        // 2. Большая польза; при равенстве — меньший расход, затем индекс
        Integer[] byBenefit = makeOrder();
        Arrays.sort(byBenefit, (a, b) -> {
            if (benefit[a] != benefit[b]) return benefit[b] - benefit[a];
            if (cost[a] != cost[b]) return cost[a] - cost[b];
            return a - b;
        });
        solve(byBenefit, W);

        // 3. Польза/расход (по убыванию); при равенстве — меньший расход, затем индекс
        Integer[] byRatio = makeOrder();
        Arrays.sort(byRatio, (a, b) -> {
            // сравниваем benefit[a]/cost[a] и benefit[b]/cost[b] без деления:
            long left = (long) benefit[a] * cost[b];
            long right = (long) benefit[b] * cost[a];
            if (left != right) return left > right ? -1 : 1;
            if (cost[a] != cost[b]) return cost[a] - cost[b];
            return a - b;
        });
        solve(byRatio, W);
    }

    static Integer[] makeOrder() {
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        return order;
    }

    // Идём по объектам в заданном порядке и берём каждый, если он помещается
    static void solve(Integer[] order, int W) {
        long totalCost = 0;
        long totalBenefit = 0;
        StringBuilder indexes = new StringBuilder();
        int[] chosen = new int[n];
        int count = 0;
        for (int k = 0; k < n; k++) {
            int i = order[k];
            if (totalCost + cost[i] <= W) {
                totalCost += cost[i];
                totalBenefit += benefit[i];
                chosen[count++] = i;
            }
        }
        for (int k = 0; k < count; k++) {
            if (k > 0) indexes.append(" ");
            indexes.append(chosen[k]);
        }
        System.out.println(totalCost + " " + totalBenefit + " " + indexes);
    }
}
