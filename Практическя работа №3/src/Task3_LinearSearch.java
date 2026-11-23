import java.io.PrintWriter;
import java.util.Random;

/**
 * Задание 3. Линейный поиск O(N).
 *
 * Гипотеза: в худшем случае просматриваем весь массив, в среднем половину,
 * а если искомое стоит первым - один элемент.
 *
 * Случаи:
 *  - первый элемент      (лучший, ждём O(1))
 *  - случайный элемент   (средний, ждём ~N/2)
 *  - отсутствующий       (худший, ждём N)
 */
public class Task3_LinearSearch {

    static final int[] SIZES = {10, 100, 1_000, 2_000, 4_000, 8_000, 16_000, 32_000, 64_000, 128_000};
    static final int T_LEN = 1 << 10;
    static final int T_MASK = T_LEN - 1;

    /** Линейный поиск: индекс элемента или -1. */
    static int linearSearch(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) throws Exception {
        try (PrintWriter out = Bench.openCsv("task3.csv")) {
            run(out);
        }
    }

    static void run(PrintWriter out) {
        Random rnd = new Random(3);

        for (int n : SIZES) {
            // массив из чисел 0..N-1, перемешанный
            int[] array = new int[n];
            for (int i = 0; i < n; i++) array[i] = i;
            for (int i = n - 1; i > 0; i--) {
                int j = rnd.nextInt(i + 1);
                int t = array[i]; array[i] = array[j]; array[j] = t;
            }

            int[] first = new int[T_LEN];
            int[] random = new int[T_LEN];
            int[] missing = new int[T_LEN];
            for (int i = 0; i < T_LEN; i++) {
                first[i] = array[0];
                random[i] = array[rnd.nextInt(n)];
                missing[i] = -1;                      // в массиве только числа >= 0
            }

            Bench.report(out, "первый элемент", n, Bench.measure(reps -> search(array, first, reps)));
            Bench.report(out, "случайный элемент", n, Bench.measure(reps -> search(array, random, reps)));
            Bench.report(out, "отсутствующий", n, Bench.measure(reps -> search(array, missing, reps)));
        }
    }

    static long search(int[] array, int[] targets, long reps) {
        long s = 0;
        for (long i = 0; i < reps; i++) {
            s += linearSearch(array, targets[(int) i & T_MASK]);
        }
        return s;
    }
}
