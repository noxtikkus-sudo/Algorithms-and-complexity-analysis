import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RequestQueueTest {
    @Test
    void newQueueIsEmpty() {
        RequestQueue queue = new RequestQueue(3);
        assertTrue(queue.isEmpty());
        assertFalse(queue.isFull());
        assertEquals(0, queue.size());
    }

    @Test
    void worksInFifoOrder() {
        RequestQueue queue = new RequestQueue(3);
        queue.add(10);
        queue.add(20);
        queue.add(30);

        assertTrue(queue.isFull());
        assertEquals(10, queue.peek());
        assertEquals(10, queue.remove());
        assertEquals(20, queue.remove());
        assertEquals(30, queue.remove());
        assertTrue(queue.isEmpty());
    }

    @Test
    void supportsCircularMovement() {
        RequestQueue queue = new RequestQueue(3);
        queue.add(1);
        queue.add(2);
        queue.add(3);
        assertEquals(1, queue.remove());
        queue.add(4);
        assertEquals(2, queue.remove());
        assertEquals(3, queue.remove());
        assertEquals(4, queue.remove());
    }

    @Test
    void throwsWhenFullOrEmpty() {
        RequestQueue queue = new RequestQueue(1);
        assertThrows(IllegalStateException.class, queue::remove);
        assertThrows(IllegalStateException.class, queue::peek);
        queue.add(7);
        assertThrows(IllegalStateException.class, () -> queue.add(8));
        assertEquals(7, queue.peek());
    }

    @Test
    void rejectsWrongCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new RequestQueue(0));
    }
}
