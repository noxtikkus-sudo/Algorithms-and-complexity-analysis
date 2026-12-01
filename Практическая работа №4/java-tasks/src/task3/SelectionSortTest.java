package task3;

import java.util.Arrays;

public class SelectionSortTest {

    static void check(String name, int[] a, String expectedArray, long expectedComparisons, long expectedSwaps) {
        SelectionSort.sort(a);

        if (Arrays.toString(a).equals(expectedArray)
                && SelectionSort.comparisons == expectedComparisons
                && SelectionSort.swaps == expectedSwaps) {
            System.out.println("OK: " + name);
        } else {
            System.out.println("ОШИБКА: " + name + ", получено " + Arrays.toString(a)
                    + ", сравнений " + SelectionSort.comparisons
                    + ", обменов " + SelectionSort.swaps);
        }
    }

    public static void main(String[] args) {
        check("пример из условия", new int[]{5, 4, 1, 3, 2}, "[1, 2, 3, 4, 5]", 10, 4);
        check("уже отсортирован", new int[]{1, 2, 3}, "[1, 2, 3]", 3, 0);
        check("одинаковые числа", new int[]{2, 1, 2}, "[1, 2, 2]", 3, 1);
        check("один элемент", new int[]{7}, "[7]", 0, 0);
    }
}
