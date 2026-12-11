/** Дек на кольцевом массиве фиксированной ёмкости. */
public class CircularDeque {
    private final int[] data;
    private int head;
    private int size;

    public CircularDeque() {
        this(1000);
    }

    public CircularDeque(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость должна быть положительной");
        }
        data = new int[capacity];
        head = 0;
        size = 0;
    }

    public void addFirst(int value) {
        checkNotFull();
        head = (head - 1 + data.length) % data.length;
        data[head] = value;
        size++;
    }

    public void addLast(int value) {
        checkNotFull();
        int tail = (head + size) % data.length;
        data[tail] = value;
        size++;
    }

    public int removeFirst() {
        checkNotEmpty();
        int result = data[head];
        head = (head + 1) % data.length;
        size--;
        return result;
    }

    public int removeLast() {
        checkNotEmpty();
        int tail = (head + size - 1) % data.length;
        int result = data[tail];
        size--;
        return result;
    }

    public int getFirst() {
        checkNotEmpty();
        return data[head];
    }

    public int getLast() {
        checkNotEmpty();
        return data[(head + size - 1) % data.length];
    }

    // Индекс считается от текущей головы дека, начиная с нуля.
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Неверный индекс");
        }
        return data[(head + index) % data.length];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void checkNotFull() {
        if (size == data.length) {
            throw new IllegalStateException("Дек заполнен");
        }
    }

    private void checkNotEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Дек пуст");
        }
    }
}
