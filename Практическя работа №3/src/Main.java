import java.io.PrintWriter;

/** Запускает все пять заданий подряд. Результаты падают в папку results/. */
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Задание 1: O(1) ===");
        try (PrintWriter out = Bench.openCsv("task1.csv")) { Task1_Constant.run(out); }

        System.out.println("=== Задание 2: O(log N) ===");
        try (PrintWriter out = Bench.openCsv("task2.csv")) { Task2_Logarithmic.run(out); }

        System.out.println("=== Задание 3: линейный поиск ===");
        try (PrintWriter out = Bench.openCsv("task3.csv")) { Task3_LinearSearch.run(out); }

        System.out.println("=== Задание 4: подсчёт по условию ===");
        try (PrintWriter out = Bench.openCsv("task4.csv")) { Task4_CountGreater.run(out); }

        System.out.println("=== Задание 5: поиск максимума ===");
        try (PrintWriter out = Bench.openCsv("task5.csv")) { Task5_FindMax.run(out); }

        System.out.println("Готово. Таблицы лежат в results/");
    }
}
