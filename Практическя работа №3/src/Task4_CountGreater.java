import java.io.PrintWriter;
import java.util.Random;

/**
 * Задание 4. Подсчёт элементов, которые больше target. O(N).
 *
 * Гипотеза: всегда проходим весь массив, значит время зависит от N,
 * а от того, сколько элементов подошло - не должно.
 *
 * Случаи:
 *  - подходят все элементы
 *  - подходит примерно половина (случайные данные, target посередине)
 *  - не подходит ни один
 */
public class Task4_CountGreater {

    static final int[] SIZES = {10, 100, 1_000, 2_000, 4_000, 8_000, 16_000, 32_000, 64_000, 128_000};
    static final int MAX_VALUE = 1_000_000;   // в массиве числа от 0 до 999 999

    static int countGreater(int[] a, int target) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > target) count++;
        }
        return count;
    }

    public static void main(String[] args) throws Exception {
        try (PrintWriter out = Bench.openCsv("task4.csv")) {
            run(out);
        }
    }

    static void run(PrintWriter out) {
        Random rnd = new Random(4);

        for (int n : SIZES) {
            int[] array = new int[n];
            for (int i = 0; i < n; i++) array[i] = rnd.nextInt(MAX_VALUE);

            // target чуть-чуть меняем от вызова к вызову (на 0..3), чтобы JIT
            // не догадался, что результат одинаковый, и не посчитал его один раз
            Bench.report(out, "все подходят", n, Bench.measure(reps -> count(array, -4, reps)));
            Bench.report(out, "половина подходит", n, Bench.measure(reps -> count(array, MAX_VALUE / 2, reps)));
            Bench.report(out, "ни один не подходит", n, Bench.measure(reps -> count(array, MAX_VALUE, reps)));
        }
    }

    static long count(int[] array, int baseTarget, long reps) {
        long s = 0;
        for (long i = 0; i < reps; i++) {
            s += countGreater(array, baseTarget + ((int) i & 3));
        }
        return s;
    }
}
