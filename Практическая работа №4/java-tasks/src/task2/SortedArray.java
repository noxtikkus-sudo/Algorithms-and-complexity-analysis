package task2;

// Задание 2: массив, который всегда отсортирован
public class SortedArray {

    private int[] data = new int[10];
    private int size = 0;

    // первая позиция, где элемент >= x
    private int lowerBound(int x) {
        int left = 0;
        int right = size;
        while (left < right) {
            int mid = (left + right) / 2;
            if (data[mid] < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    // первая позиция, где элемент > x
    private int upperBound(int x) {
        int left = 0;
        int right = size;
        while (left < right) {
            int mid = (left + right) / 2;
            if (data[mid] <= x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public void add(int x) {
        // если место закончилось, делаем массив в 2 раза больше
        if (size == data.length) {
            int[] bigger = new int[data.length * 2];
            for (int i = 0; i < size; i++) {
                bigger[i] = data[i];
            }
            data = bigger;
        }

        int pos = lowerBound(x);

        // сдвигаем элементы вправо и ставим x на освободившееся место
        for (int i = size; i > pos; i--) {
            data[i] = data[i - 1];
        }
        data[pos] = x;
        size++;
    }

    public boolean contains(int x) {
        int pos = lowerBound(x);
        return pos < size && data[pos] == x;
    }

    public void remove(int x) {
        if (!contains(x)) {
            return; // такого числа нет, удалять нечего
        }

        int pos = lowerBound(x);

        // сдвигаем элементы влево
        for (int i = pos; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
    }

    public int countRange(int l, int r) {
        if (l > r) {
            return 0;
        }
        return upperBound(r) - lowerBound(l);
    }

    public String toString() {
        String result = "";
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                result += " ";
            }
            result += data[i];
        }
        return result;
    }
}
