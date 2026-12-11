import java.util.Scanner;

/** Задачи, которые решаются с помощью собственной минимальной кучи. */
public class MinHeapTasks {

    /**
     * Возвращает минимальную стоимость соединения всех кабелей.
     * Каждый раз соединяем два самых коротких кабеля.
     */
    public static long minimumCableCost(int[] cables) {
        IntMinHeap heap = new IntMinHeap();
        for (int cable : cables) {
            if (cable < 0) {
                throw new IllegalArgumentException("Длина кабеля не может быть отрицательной");
            }
            heap.add(cable);
        }

        long totalCost = 0;
        while (heap.size() > 1) {
            int first = heap.removeMin();
            int second = heap.removeMin();
            long combined = (long) first + second;
            if (combined > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Сумма длин слишком большая для кучи int");
            }

            totalCost += combined;
            heap.add((int) combined);
        }

        return totalCost;
    }

    /**
     * Объединяет несколько уже отсортированных списков в один отсортированный.
     * В кучу кладём текущий элемент каждого списка.
     */
    public static int[] mergeSortedLists(int[][] lists) {
        IntMinHeap heap = new IntMinHeap();
        int totalSize = 0;

        // Добавляем все элементы списков в нашу минимальную кучу.
        for (int[] list : lists) {
            totalSize += list.length;
            for (int value : list) {
                heap.add(value);
            }
        }

        // Извлечение из минимальной кучи сразу даёт отсортированный результат.
        int[] result = new int[totalSize];
        for (int i = 0; i < result.length; i++) {
            result[i] = heap.removeMin();
        }

        return result;
    }

    // Формат ввода: количество кабелей, затем их длины.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] cables = new int[n];

        for (int i = 0; i < n; i++) {
            cables[i] = scanner.nextInt();
        }

        System.out.println(minimumCableCost(cables));
    }
}
