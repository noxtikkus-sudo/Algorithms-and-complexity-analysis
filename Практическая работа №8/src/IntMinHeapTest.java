import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IntMinHeapTest {
    @Test
    void newHeapIsEmpty() {
        IntMinHeap heap = new IntMinHeap();
        assertTrue(heap.isEmpty());
        assertEquals(0, heap.size());
    }

    @Test
    void removesElementsInAscendingOrder() {
        IntMinHeap heap = new IntMinHeap();
        heap.add(9);
        heap.add(1);
        heap.add(4);
        heap.add(1);
        assertEquals(1, heap.peek());
        assertEquals(1, heap.removeMin());
        assertEquals(1, heap.removeMin());
        assertEquals(4, heap.removeMin());
        assertEquals(9, heap.removeMin());
        assertTrue(heap.isEmpty());
    }

    @Test
    void growsWhenArrayIsFull() {
        IntMinHeap heap = new IntMinHeap();
        for (int i = 20; i >= 0; i--) {
            heap.add(i);
        }
        for (int i = 0; i <= 20; i++) {
            assertEquals(i, heap.removeMin());
        }
    }

    @Test
    void throwsWhenEmpty() {
        IntMinHeap heap = new IntMinHeap();
        assertThrows(IllegalStateException.class, heap::peek);
        assertThrows(IllegalStateException.class, heap::removeMin);
    }
}
