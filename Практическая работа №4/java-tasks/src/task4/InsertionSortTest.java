package task4;

import java.util.Arrays;

public class InsertionSortTest {

    static void check(String name, int[] a, String expectedArray, long expectedShifts) {
        long shifts = InsertionSort.sort(a);

        if (Arrays.toString(a).equals(expectedArray) && shifts == expectedShifts) {
            System.out.println("OK: " + name);
        } else {
            System.out.println("ОШИБКА: " + name + ", получено " + Arrays.toString(a)
                    + ", сдвигов " + shifts);
        }
    }

    public static void main(String[] args) {
        check("пример из условия", new int[]{2, 5, 8, 4}, "[2, 4, 5, 8]", 2);
        check("уже отсортирован", new int[]{1, 2, 3}, "[1, 2, 3]", 0);
        check("обратный порядок", new int[]{3, 2, 1}, "[1, 2, 3]", 3);
        check("одинаковые числа", new int[]{2, 2, 2}, "[2, 2, 2]", 0);
    }
}
