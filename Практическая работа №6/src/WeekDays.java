import java.util.Scanner;

public class WeekDays {

    // Небольшой класс для хранения занятия и его дня недели.
    public static class Lesson {
        public int day;
        public String name;

        public Lesson(int day, String name) {
            this.day = day;
            this.name = name;
        }
    }

    // Стабильная сортировка записей расписания по дню недели.
    public static void stableCountingSort(Lesson[] lessons) {
        int[] count = new int[8];

        for (Lesson lesson : lessons) {
            if (lesson.day < 1 || lesson.day > 7) {
                throw new IllegalArgumentException("День недели должен быть от 1 до 7");
            }
            count[lesson.day]++;
        }

        // Для каждого дня находим конечную позицию его группы.
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        Lesson[] result = new Lesson[lessons.length];

        // Идём с конца, чтобы сохранить порядок занятий одного дня.
        for (int i = lessons.length - 1; i >= 0; i--) {
            int day = lessons[i].day;
            result[count[day] - 1] = lessons[i];
            count[day]--;
        }

        // Возвращаем отсортированные записи в исходный массив.
        System.arraycopy(result, 0, lessons, 0, lessons.length);
    }

    // Сортировка подсчётом для дней недели от 1 до 7.
    public static void countingSort(int[] days) {
        int[] count = new int[8];

        // Проверяем значения и считаем количество каждого дня.
        for (int day : days) {
            if (day < 1 || day > 7) {
                throw new IllegalArgumentException("День недели должен быть от 1 до 7");
            }
            count[day]++;
        }

        // Записываем дни обратно в массив по возрастанию.
        // Поскольку одинаковые дни равны, их исходный порядок не меняется.
        int index = 0;
        for (int day = 1; day <= 7; day++) {
            for (int j = 0; j < count[day]; j++) {
                days[index] = day;
                index++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] days = new int[n];

        for (int i = 0; i < n; i++) {
            days[i] = scanner.nextInt();
        }

        countingSort(days);

        for (int day : days) {
            System.out.print(day + " ");
        }
        System.out.println();
    }
}
