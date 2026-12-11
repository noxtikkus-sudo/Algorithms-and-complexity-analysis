/**
 * Кольцевая очередь заявок на массиве фиксированной ёмкости.
 */
public class RequestQueue {
    private final int[] data;
    private int head;
    private int tail;
    private int size;

    public RequestQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость должна быть положительной");
        }
        data = new int[capacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    // Добавляет номер заявки в конец очереди.
    public void add(int requestNumber) {
        if (isFull()) {
            throw new IllegalStateException("Очередь заполнена");
        }

        data[tail] = requestNumber;
        tail = (tail + 1) % data.length;
        size++;
    }

    // Удаляет и возвращает первую заявку.
    public int remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }

        int result = data[head];
        head = (head + 1) % data.length;
        size--;
        return result;
    }

    // Возвращает первую заявку, не удаляя её.
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return data[head];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == data.length;
    }
}
