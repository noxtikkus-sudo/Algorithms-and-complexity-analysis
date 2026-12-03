import java.util.Scanner;

public class QuickSort {

    public static void quickSort(int[] a, int left, int right) {
        if (left >= right) {
            return;
        }

        int pivot = a[left + (right - left) / 2];
        int i = left;
        int j = right;

        while (i <= j) {
            // ищем слева элемент не меньше опорного
            while (a[i] < pivot) {
                i++;
            }
            // ищем справа элемент не больше опорного
            while (a[j] > pivot) {
                j--;
            }
            // меняем их местами
            if (i <= j) {
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                i++;
                j--;
            }
        }

        quickSort(a, left, j);
        quickSort(a, i, right);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        quickSort(a, 0, n - 1);

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
}
