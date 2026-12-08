import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class WagonNumbersTest {

    @Test
    void testEmptyArray() {
        int[] array = {};
        WagonNumbers.radixSort(array);
        assertArrayEquals(new int[]{}, array);
    }

    @Test
    void testOneNumber() {
        int[] array = {42};
        WagonNumbers.radixSort(array);
        assertArrayEquals(new int[]{42}, array);
    }

    @ParameterizedTest
    @MethodSource("testData")
    void testRadixSort(int[] array, int[] expected) {
        WagonNumbers.radixSort(array);
        assertArrayEquals(expected, array);
    }

    static Stream<Arguments> testData() {
        return Stream.of(
            Arguments.of(new int[]{9999, 12, 100, 12}, new int[]{12, 12, 100, 9999}),
            Arguments.of(new int[]{7, 70, 700}, new int[]{7, 70, 700}),
            Arguments.of(new int[]{0, 9999, 1, 1000, 10}, new int[]{0, 1, 10, 1000, 9999}),
            Arguments.of(new int[]{5, 5, 5, 5}, new int[]{5, 5, 5, 5}),
            Arguments.of(new int[]{321, 123, 213, 132}, new int[]{123, 132, 213, 321})
        );
    }
}
