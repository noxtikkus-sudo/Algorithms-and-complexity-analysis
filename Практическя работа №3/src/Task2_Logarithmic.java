import java.io.PrintWriter;
import java.util.Random;

/**
 * Задание 2. Логарифмическая сложность O(log N): бинарный поиск.
 *
 * Гипотеза: на каждом шаге отрезок поиска сжимается вдвое, значит шагов ~log2(N).
 *
 * Случаи:
 *  - первый элемент
 *  - случайный элемент
 *  - отсутствующий элемент
 *
 * Размеры те же, что в задании, плюс два больших (1 млн и 10 млн),
 * потому что на маленьких N логарифм почти не отличить от константы.
 */
public class Task2_Logarithmic {

    static final int[] SIZES = {10, 100, 1_000, 2_000, 4_000, 8_000, 16_000, 32_000, 64_000, 128_000,
            1_000_000, 10_000_000};
    static final int T_LEN = 1 << 12;
    static final int T_MASK = T_LEN - 1;

    /** Бинарный поиск: индекс элемента или -1. */
    static int binarySearch(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] == target) return mid;
            if (a[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) throws Exception {
        try (PrintWriter out = Bench.openCsv("task2.csv")) {
            run(out);
        }
    }

    static void run(PrintWriter out) {
        Random rnd = new Random(2);

        for (int n : SIZES) {
            // отсортированный массив из чётных чисел: 0, 2, 4, ...
            // нечётное число точно в нём отсутствует
            int[] array = new int[n];
            for (int i = 0; i < n; i++) array[i] = 2 * i;

            int[] first = new int[T_LEN];
            int[] random = new int[T_LEN];
            int[] missing = new int[T_LEN];
            for (int i = 0; i < T_LEN; i++) {
                first[i] = array[0];
                random[i] = array[rnd.nextInt(n)];
                missing[i] = 2 * rnd.nextInt(n) + 1;   // нечётное, внутри диапазона
            }

            Bench.report(out, "первый элемент", n, Bench.measure(reps -> search(array, first, reps)));
            Bench.report(out, "случайный элемент", n, Bench.measure(reps -> search(array, random, reps)));
            Bench.report(out, "отсутствующий", n, Bench.measure(reps -> search(array, missing, reps)));
        }
    }

    static long search(int[] array, int[] targets, long reps) {
        long s = 0;
        for (long i = 0; i < reps; i++) {
            s += binarySearch(array, targets[(int) i & T_MASK]);
        }
        return s;
    }
}
