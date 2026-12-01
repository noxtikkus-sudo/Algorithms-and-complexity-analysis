package task3;

import java.util.Scanner;

// Задание 3: сортировка выбором
public class SelectionSort {

    static long comparisons = 0;
    static long swaps = 0;

    public static void sort(int[] a) {
        comparisons = 0;
        swaps = 0;

        for (int i = 0; i < a.length - 1; i++) {
            // ищем минимальный элемент в оставшейся части
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                comparisons++;
                if (a[j] < a[min]) {
                    min = j;
                }
            }

            // меняем местами, только если минимум стоит не на своём месте
            if (min != i) {
                int temp = a[i];
                a[i] = a[min];
                a[min] = temp;
                swaps++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        sort(a);

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.println(comparisons);
        System.out.println(swaps);
    }
}
