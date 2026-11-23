import java.io.IOException;
import java.io.PrintWriter;
import java.util.function.LongUnaryOperator;

/**
 * Шаблон для замеров. Все задания пользуются им.
 *
 * Идея такая:
 *  1. Одна операция (например array[index]) выполняется за пару наносекунд,
 *     а System.nanoTime() сам по себе точнее ~25 нс не мерит. Поэтому мы
 *     замеряем не одну операцию, а пачку (batch) из reps операций и делим время на reps.
 *  2. Сначала прогрев ~300 мс: JVM грузит классы, собирает статистику, JIT компилирует код.
 *  3. После прогрева подбираем reps так, чтобы одна пачка длилась ~10 мс.
 *  4. Замеряем RUNS раз (по заданию - 5) и сохраняем каждое значение.
 *
 * Результат - время ОДНОЙ операции в наносекундах.
 */
public class Bench {

    public static final int RUNS = 5;
    private static final long WARMUP_NS = 300_000_000L;   // 300 мс прогрева
    private static final long TARGET_BATCH_NS = 10_000_000L; // одна пачка ~10 мс
    private static final long MAX_REPS = 1L << 28;

    /** Сюда складываем результаты, чтобы JIT не выкинул "ненужные" вычисления. */
    public static volatile long sink;

    /**
     * @param batch функция "выполни reps операций и верни любой результат"
     * @return время одной операции в нс, RUNS значений
     */
    public static double[] measure(LongUnaryOperator batch) {
        // --- прогрев ---
        long reps = 1;
        double nsPerOp = 1;
        long start = System.nanoTime();
        while (System.nanoTime() - start < WARMUP_NS) {
            long t0 = System.nanoTime();
            sink += batch.applyAsLong(reps);
            long dt = System.nanoTime() - t0;
            nsPerOp = Math.max(dt, 1) / (double) reps;
            if (dt < TARGET_BATCH_NS && reps < MAX_REPS) {
                reps *= 2;
            }
        }

        // --- после прогрева код уже быстрый, подбираем reps заново ---
        reps = (long) (TARGET_BATCH_NS / nsPerOp);
        reps = Math.max(1, Math.min(reps, MAX_REPS));

        // --- сами замеры ---
        double[] result = new double[RUNS];
        for (int r = 0; r < RUNS; r++) {
            long t0 = System.nanoTime();
            sink += batch.applyAsLong(reps);
            long dt = System.nanoTime() - t0;
            result[r] = dt / (double) reps;
        }
        return result;
    }

    /** Открывает csv-файл и пишет шапку: Случай;N;Замер 1..5 */
    public static PrintWriter openCsv(String fileName) throws IOException {
        PrintWriter out = new PrintWriter("results/" + fileName, "UTF-8");
        // BOM в начале и разделитель ";" нужны, чтобы русский Excel открыл файл
        // сразу правильно: нормальные буквы и каждое значение в своей колонке
        out.print('\uFEFF');
        StringBuilder head = new StringBuilder("Случай;N");
        for (int i = 1; i <= RUNS; i++) head.append(";Замер ").append(i);
        out.println(head);
        return out;
    }

    /** Пишет одну строку в csv и дублирует в консоль. */
    public static void report(PrintWriter out, String caseName, int n, double[] runs) {
        StringBuilder sb = new StringBuilder(caseName).append(';').append(n);
        double sum = 0;
        for (double v : runs) {
            // десятичная запятая, как в русском Excel
            sb.append(';').append(String.format(java.util.Locale.US, "%.4f", v).replace('.', ','));
            sum += v;
        }
        out.println(sb);
        out.flush();
        System.out.printf(java.util.Locale.US, "%-22s N=%-10d среднее = %.3f нс%n",
                caseName, n, sum / runs.length);
    }
}
