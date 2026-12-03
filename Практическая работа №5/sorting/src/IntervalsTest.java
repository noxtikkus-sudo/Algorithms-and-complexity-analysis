import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class IntervalsTest {

    @Test
    void testBaseCase() {
        int[][] result = Intervals.merge(new int[][]{{1, 3}});
        assertArrayEquals(new int[][]{{1, 3}}, result);
    }

    @ParameterizedTest
    @MethodSource("testData")
    void testRecursiveCase(int[][] intervals, int[][] expected) {
        assertArrayEquals(expected, Intervals.merge(intervals));
    }

    static Stream<Arguments> testData() {
        return Stream.of(
            Arguments.of(new int[][]{{1, 3}, {2, 6}, {8, 10}, {9, 12}, {15, 16}}, new int[][]{{1, 6}, {8, 12}, {15, 16}}),
            Arguments.of(new int[][]{{1, 3}, {3, 5}}, new int[][]{{1, 5}}),
            Arguments.of(new int[][]{{1, 10}, {2, 3}}, new int[][]{{1, 10}}),
            Arguments.of(new int[][]{{5, 6}, {1, 2}}, new int[][]{{1, 2}, {5, 6}})
        );
    }
}
