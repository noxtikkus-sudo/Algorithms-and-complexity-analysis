package task4;

import java.util.Scanner;

// Задание 4: сортировка вставками и подсчёт сдвигов
public class InsertionSort {

    // сортирует массив и возвращает количество сдвигов
    public static long sort(int[] a) {
        long shifts = 0;

        for (int i = 1; i < a.length; i++) {
            int current = a[i];
            int j = i - 1;

            // сдвигаем вправо все элементы, которые больше current
            while (j >= 0 && a[j] > current) {
                a[j + 1] = a[j];
                j--;
                shifts++;
            }
            a[j + 1] = current;
        }
        return shifts;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // по условию каждый элемент сдвигается не более чем на k позиций,
        // поэтому в самом алгоритме k не нужен, а работает он за O(n * k)
        int k = sc.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        long shifts = sort(a);

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.println(shifts);
    }
}
