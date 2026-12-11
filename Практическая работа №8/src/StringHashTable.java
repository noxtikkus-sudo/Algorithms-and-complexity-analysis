/** Хеш-таблица строк с разрешением коллизий методом цепочек. */
public class StringHashTable {
    private static final int INITIAL_CAPACITY = 8;
    private static final double MAX_LOAD_FACTOR = 0.75;

    // Один элемент односвязного списка в корзине.
    private static class Node {
        String key;
        String value;
        Node next;

        Node(String key, String value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node[] buckets;
    private int size;

    public StringHashTable() {
        buckets = new Node[INITIAL_CAPACITY];
        size = 0;
    }

    // Добавляет пару или обновляет значение существующего ключа.
    public void put(String key, String value) {
        checkKey(key);
        if (value == null) {
            throw new IllegalArgumentException("Значение не должно быть null");
        }

        int index = indexFor(key, buckets.length);
        Node current = buckets[index];

        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        // Перед добавлением проверяем, не станет ли таблица слишком заполненной.
        if ((size + 1.0) / buckets.length > MAX_LOAD_FACTOR) {
            resize();
            index = indexFor(key, buckets.length);
        }

        buckets[index] = new Node(key, value, buckets[index]);
        size++;
    }

    // Возвращает значение по ключу или null, если ключа нет.
    public String get(String key) {
        checkKey(key);
        Node current = buckets[indexFor(key, buckets.length)];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    // Удаляет ключ. Возвращает true, если ключ был найден.
    public boolean remove(String key) {
        checkKey(key);
        int index = indexFor(key, buckets.length);
        Node current = buckets[index];
        Node previous = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public boolean containsKey(String key) {
        return get(key) != null;
    }

    public int size() {
        return size;
    }

    // Переносит все пары в новый массив большей ёмкости.
    private void resize() {
        Node[] oldBuckets = buckets;
        buckets = new Node[oldBuckets.length * 2];

        for (Node head : oldBuckets) {
            Node current = head;
            while (current != null) {
                Node next = current.next;
                int index = indexFor(current.key, buckets.length);
                current.next = buckets[index];
                buckets[index] = current;
                current = next;
            }
        }
    }

    private int indexFor(String key, int capacity) {
        return Math.floorMod(hash(key), capacity);
    }

    private int hash(String key) {
        return key.hashCode();
    }

    private void checkKey(String key) {
        if (key == null) {
            throw new IllegalArgumentException("Ключ не должен быть null");
        }
    }
}
