import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AppRatingsTest {

    @Test
    void testEmptyArray() {
        double[] ratings = {};
        AppRatings.bucketSort(ratings);
        assertArrayEquals(new double[]{}, ratings);
    }

    @ParameterizedTest
    @MethodSource("testData")
    void testBucketSort(double[] ratings, double[] expected) {
        AppRatings.bucketSort(ratings);
        assertArrayEquals(expected, ratings, 0.000001);
    }

    @Test
    void testRatingOutsideRange() {
        double[] ratings = {0.2, 1.5, 0.8};
        assertThrows(IllegalArgumentException.class, () -> AppRatings.bucketSort(ratings));
    }

    static Stream<Arguments> testData() {
        return Stream.of(
            Arguments.of(new double[]{0.72, 0.18, 0.50, 0.03},
                         new double[]{0.03, 0.18, 0.50, 0.72}),
            Arguments.of(new double[]{0.66, 0.66, 0.10},
                         new double[]{0.10, 0.66, 0.66}),
            Arguments.of(new double[]{1.0, 0.0, 0.5},
                         new double[]{0.0, 0.5, 1.0}),
            Arguments.of(new double[]{0.25}, new double[]{0.25}),
            Arguments.of(new double[]{0.4, 0.4, 0.4},
                         new double[]{0.4, 0.4, 0.4})
        );
    }
}
