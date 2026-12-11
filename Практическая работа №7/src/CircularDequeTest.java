import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CircularDequeTest {
    @Test
    void addsAndRemovesFromBothEnds() {
        CircularDeque deque = new CircularDeque(4);
        deque.addFirst(2);
        deque.addFirst(1);
        deque.addLast(3);
        deque.addLast(4);

        assertEquals(1, deque.getFirst());
        assertEquals(4, deque.getLast());
        assertEquals(3, deque.get(2));
        assertEquals(1, deque.removeFirst());
        assertEquals(4, deque.removeLast());
        assertEquals(2, deque.removeFirst());
        assertEquals(3, deque.removeLast());
        assertTrue(deque.isEmpty());
    }

    @Test
    void supportsCircularIndexMovement() {
        CircularDeque deque = new CircularDeque(3);
        deque.addLast(10);
        deque.addLast(20);
        assertEquals(10, deque.removeFirst());
        deque.addLast(30);
        deque.addLast(40);
        assertEquals(20, deque.get(0));
        assertEquals(30, deque.get(1));
        assertEquals(40, deque.get(2));
    }

    @Test
    void throwsOnOverflowAndEmptyOperations() {
        CircularDeque deque = new CircularDeque(1);
        assertThrows(IllegalStateException.class, deque::removeFirst);
        assertThrows(IllegalStateException.class, deque::removeLast);
        assertThrows(IllegalStateException.class, deque::getFirst);
        assertThrows(IllegalStateException.class, deque::getLast);
        deque.addLast(5);
        assertThrows(IllegalStateException.class, () -> deque.addFirst(6));
        assertThrows(IndexOutOfBoundsException.class, () -> deque.get(1));
    }

    @Test
    void rejectsNegativeIndexAndWrongCapacity() {
        CircularDeque deque = new CircularDeque(2);
        deque.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> deque.get(-1));
        assertThrows(IllegalArgumentException.class, () -> new CircularDeque(0));
    }
}
