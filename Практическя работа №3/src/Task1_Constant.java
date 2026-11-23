import java.io.PrintWriter;
import java.util.Random;

/**
 * Задание 1. Константная сложность O(1): доступ к элементу массива по индексу.
 *
 * Гипотеза: время array[index] не зависит от N.
 */
public class Task1_Constant {

    static final int[] SIZES = {10, 100, 1_000, 2_000, 4_000, 8_000, 16_000, 32_000, 64_000, 128_000};
    static final int IDX_LEN = 1 << 16;      // сколько индексов заготовим заранее
    static final int IDX_MASK = IDX_LEN - 1;

    public static void main(String[] args) throws Exception {
        try (PrintWriter out = Bench.openCsv("task1.csv")) {
            run(out);
        }
    }

    static void run(PrintWriter out) {
        Random rnd = new Random(1);

        for (int n : SIZES) {
            // массив длины N, заполняем случайными числами
            int[] array = new int[n];
            for (int i = 0; i < n; i++) array[i] = rnd.nextInt();

            // заранее готовим случайные индексы, чтобы генерация не попала в замер
            int[] idx = new int[IDX_LEN];
            for (int i = 0; i < IDX_LEN; i++) idx[i] = rnd.nextInt(n);

            double[] runs = Bench.measure(reps -> {
                long s = 0;
                for (long i = 0; i < reps; i++) {
                    s += array[idx[(int) i & IDX_MASK]];   // <-- то, что меряем
                }
                return s;
            });

            Bench.report(out, "array[index]", n, runs);
        }
    }
}
