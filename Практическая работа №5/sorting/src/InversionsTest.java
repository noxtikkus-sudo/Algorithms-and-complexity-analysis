import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InversionsTest {

    @Test
    void testBaseCase() {
        assertEquals(0, Inversions.countInversions(new int[]{42}));
    }

    @ParameterizedTest
    @MethodSource("testData")
    void testRecursiveCase(int[] array, long expected) {
        assertEquals(expected, Inversions.countInversions(array));
    }

    static Stream<Arguments> testData() {
        return Stream.of(
            Arguments.of(new int[]{2, 4, 1, 3, 5}, 3L),
            Arguments.of(new int[]{4, 3, 2, 1}, 6L),
            Arguments.of(new int[]{2, 2, 2}, 0L),
            Arguments.of(new int[]{}, 0L)
        );
    }
}
