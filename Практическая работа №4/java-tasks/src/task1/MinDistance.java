package task1;

import java.util.Scanner;

// Задание 1: минимальное расстояние от x до элемента массива
public class MinDistance {

    public static long minDistance(long[] a, long x) {
        // бинарным поиском ищем первый элемент, который >= x
        int left = 0;
        int right = a.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (a[mid] < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        // ближайший элемент: либо a[left], либо тот, что перед ним
        long best = Long.MAX_VALUE;
        if (left < a.length) {
            best = a[left] - x;
        }
        if (left > 0 && x - a[left - 1] < best) {
            best = x - a[left - 1];
        }
        return best;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();

        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }

        for (int i = 0; i < q; i++) {
            long x = sc.nextLong();
            System.out.println(minDistance(a, x));
        }
    }
}
