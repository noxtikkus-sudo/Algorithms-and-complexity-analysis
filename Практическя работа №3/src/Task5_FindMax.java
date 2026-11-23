import java.io.PrintWriter;
import java.util.Random;

/**
 * Задание 5 (самостоятельное). Поиск максимума в массиве. O(N).
 *
 * Гипотеза: любой случай требует пройти весь массив ровно один раз, значит O(N)
 * и в лучшем, и в среднем, и в худшем случае. Разница может быть только из-за
 * того, как часто обновляется максимум (а значит, как часто срабатывает if):
 *
 *  - лучший:  массив по убыванию  -> максимум стоит первым, if не срабатывает ни разу
 *  - средний: случайный массив    -> максимум обновится всего ~ln(N) раз
 *  - худший:  массив по возрастанию -> максимум обновляется на каждом шаге
 */
public class Task5_FindMax {

    static final int[] SIZES = {10, 100, 1_000, 2_000, 4_000, 8_000, 16_000, 32_000, 64_000, 128_000};

    static int findMax(int[] a) {
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) max = a[i];
        }
        return max;
    }

    public static void main(String[] args) throws Exception {
        try (PrintWriter out = Bench.openCsv("task5.csv")) {
            run(out);
        }
    }

    static void run(PrintWriter out) {
        Random rnd = new Random(5);

        for (int n : SIZES) {
            int[] best = new int[n];    // по убыванию
            int[] avg = new int[n];     // случайный
            int[] worst = new int[n];   // по возрастанию
            for (int i = 0; i < n; i++) {
                best[i] = n - i;
                avg[i] = rnd.nextInt();
                worst[i] = i;
            }

            Bench.report(out, "лучший (по убыванию)", n, Bench.measure(reps -> maxMany(best, reps)));
            Bench.report(out, "средний (случайный)", n, Bench.measure(reps -> maxMany(avg, reps)));
            Bench.report(out, "худший (по возрастанию)", n, Bench.measure(reps -> maxMany(worst, reps)));
        }
    }

    static long maxMany(int[] array, long reps) {
        long s = 0;
        for (long i = 0; i < reps; i++) {
            s += findMax(array);
        }
        return s;
    }
}
