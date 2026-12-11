import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MinHeapTasksTest {
    @Test
    void calculatesMinimumCableCost() {
        assertEquals(19, MinHeapTasks.minimumCableCost(new int[]{1, 2, 3, 4}));
    }

    @Test
    void cableCostForOneCableIsZero() {
        assertEquals(0, MinHeapTasks.minimumCableCost(new int[]{10}));
    }

    @Test
    void cableCostForEmptyArrayIsZero() {
        assertEquals(0, MinHeapTasks.minimumCableCost(new int[]{}));
    }

    @Test
    void mergesSortedListsFromAssignmentExample() {
        int[][] lists = {{1, 4, 9}, {2, 3, 10}, {0, 5}};
        assertArrayEquals(new int[]{0, 1, 2, 3, 4, 5, 9, 10},
                MinHeapTasks.mergeSortedLists(lists));
    }

    @Test
    void rejectsNegativeCableLength() {
        assertThrows(IllegalArgumentException.class,
                () -> MinHeapTasks.minimumCableCost(new int[]{2, -1}));
    }
}
