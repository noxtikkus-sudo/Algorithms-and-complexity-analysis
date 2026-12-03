import java.util.Scanner;

public class Inversions {

    public static long countInversions(int[] a) {
        return mergeSort(a, 0, a.length - 1);
    }

    // сортирует часть массива и возвращает количество инверсий в ней
    public static long mergeSort(int[] a, int left, int right) {
        if (left >= right) {
            return 0;
        }

        int middle = left + (right - left) / 2;

        long count = 0;
        count += mergeSort(a, left, middle);
        count += mergeSort(a, middle + 1, right);
        count += merge(a, left, middle, right);

        return count;
    }

    // объединяет две отсортированные половины
    public static long merge(int[] a, int left, int middle, int right) {
        int[] result = new int[right - left + 1];
        int i = left;
        int j = middle + 1;
        int k = 0;
        long count = 0;

        while (i <= middle && j <= right) {
            if (a[i] <= a[j]) {
                result[k] = a[i];
                i++;
            } else {
                result[k] = a[j];
                j++;
                // все оставшиеся элементы слева больше a[j]
                count += middle - i + 1;
            }
            k++;
        }

        while (i <= middle) {
            result[k] = a[i];
            i++;
            k++;
        }

        while (j <= right) {
            result[k] = a[j];
            j++;
            k++;
        }

        for (int x = 0; x < result.length; x++) {
            a[left + x] = result[x];
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        System.out.println(countInversions(a));
    }
}
