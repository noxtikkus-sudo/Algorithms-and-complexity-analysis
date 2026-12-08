import java.util.Scanner;

public class WagonNumbers {

    // Сортировка чисел по отдельным цифрам справа налево.
    public static void radixSort(int[] array) {
        if (array.length == 0) {
            return;
        }

        // В условии номера вагонов находятся от 0 до 9999.
        int maxNumber = 9999;

        // Сначала сортируем по единицам, потом по десяткам и так далее.
        for (int digit = 1; digit <= maxNumber; digit *= 10) {
            countingSortByDigit(array, digit);
        }
    }

    // Стабильная сортировка по одной цифре числа.
    private static void countingSortByDigit(int[] array, int digit) {
        int[] count = new int[10];
        int[] result = new int[array.length];

        // Считаем, сколько раз встречается каждая цифра.
        for (int number : array) {
            int currentDigit = (number / digit) % 10;
            count[currentDigit]++;
        }

        // Находим конечные позиции цифр в результирующем массиве.
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        // Идём с конца, чтобы сохранить порядок одинаковых цифр.
        for (int i = array.length - 1; i >= 0; i--) {
            int currentDigit = (array[i] / digit) % 10;
            result[count[currentDigit] - 1] = array[i];
            count[currentDigit]--;
        }

        // Переносим результат обратно в исходный массив.
        System.arraycopy(result, 0, array, 0, array.length);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        radixSort(numbers);

        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
