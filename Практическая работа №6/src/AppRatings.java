import java.util.ArrayList;
import java.util.Scanner;

public class AppRatings {

    // Блочная сортировка рейтингов от 0.0 до 1.0.
    public static void bucketSort(double[] ratings) {
        if (ratings.length == 0) {
            return;
        }

        int n = ratings.length;

        // Создаём n пустых блоков.
        @SuppressWarnings("unchecked")
        ArrayList<Double>[] buckets = (ArrayList<Double>[]) new ArrayList<?>[n];
        for (int i = 0; i < n; i++) {
            buckets[i] = new ArrayList<>();
        }

        // Раскладываем оценки по блокам в зависимости от их значения.
        for (double rating : ratings) {
            if (Double.isNaN(rating) || rating < 0.0 || rating > 1.0) {
                throw new IllegalArgumentException("Рейтинг должен быть от 0 до 1");
            }

            int bucketIndex = (int) (rating * n);

            // Значение 1.0 попадает в последний блок.
            if (bucketIndex == n) {
                bucketIndex = n - 1;
            }

            buckets[bucketIndex].add(rating);
        }

        // Сортируем каждый блок сортировкой вставками.
        for (int i = 0; i < n; i++) {
            insertionSort(buckets[i]);
        }

        // Собираем блоки обратно в исходный массив.
        int index = 0;
        for (int i = 0; i < n; i++) {
            for (double rating : buckets[i]) {
                ratings[index] = rating;
                index++;
            }
        }
    }

    // Сортировка вставками внутри одного небольшого блока.
    private static void insertionSort(ArrayList<Double> bucket) {
        for (int i = 1; i < bucket.size(); i++) {
            double current = bucket.get(i);
            int j = i - 1;

            while (j >= 0 && bucket.get(j) > current) {
                bucket.set(j + 1, bucket.get(j));
                j--;
            }

            bucket.set(j + 1, current);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        double[] ratings = new double[n];

        for (int i = 0; i < n; i++) {
            ratings[i] = scanner.nextDouble();
        }

        bucketSort(ratings);

        for (double rating : ratings) {
            System.out.print(rating + " ");
        }
        System.out.println();
    }
}
