/**
 * Собственная минимальная куча целых чисел на динамическом массиве.
 * В корне кучи всегда находится наименьший элемент.
 */
public class IntMinHeap {
    private int[] data;
    private int size;

    public IntMinHeap() {
        data = new int[10];
        size = 0;
    }

    // Добавляет элемент и поднимает его на нужное место.
    public void add(int value) {
        if (size == data.length) {
            grow();
        }

        data[size] = value;
        int index = size;
        size++;

        // Пока элемент меньше своего родителя, меняем их местами.
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (data[parent] <= data[index]) {
                break;
            }
            swap(parent, index);
            index = parent;
        }
    }

    // Возвращает минимальный элемент, не удаляя его.
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Куча пуста");
        }
        return data[0];
    }

    // Удаляет и возвращает минимальный элемент.
    public int removeMin() {
        if (isEmpty()) {
            throw new IllegalStateException("Куча пуста");
        }

        int result = data[0];
        size--;

        if (size > 0) {
            data[0] = data[size];
            siftDown(0);
        }

        return result;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Увеличивает массив, когда в нём заканчивается место.
    private void grow() {
        int[] newData = new int[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    // Опускает элемент вниз, пока свойство кучи не восстановится.
    private void siftDown(int index) {
        while (true) {
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            int smallest = index;

            if (left < size && data[left] < data[smallest]) {
                smallest = left;
            }
            if (right < size && data[right] < data[smallest]) {
                smallest = right;
            }
            if (smallest == index) {
                break;
            }

            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int first, int second) {
        int temp = data[first];
        data[first] = data[second];
        data[second] = temp;
    }
}
