import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class QuickSortTest {

    @Test
    void testBaseCase() {
        int[] array = {42};
        QuickSort.quickSort(array, 0, 0);
        assertArrayEquals(new int[]{42}, array);
    }

    @ParameterizedTest
    @MethodSource("testData")
    void testRecursiveCase(int[] array, int[] expected) {
        QuickSort.quickSort(array, 0, array.length - 1);
        assertArrayEquals(expected, array);
    }

    static Stream<Arguments> testData() {
        return Stream.of(
            Arguments.of(new int[]{5, 1, 4, 2, 8, 3}, new int[]{1, 2, 3, 4, 5, 8}),
            Arguments.of(new int[]{3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 3}),
            Arguments.of(new int[]{0, -5, 7, -1}, new int[]{-5, -1, 0, 7}),
            Arguments.of(new int[]{}, new int[]{})
        );
    }
}
