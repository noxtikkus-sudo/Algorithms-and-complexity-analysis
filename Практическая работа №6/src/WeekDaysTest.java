import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WeekDaysTest {

    @Test
    void testEmptyArray() {
        int[] days = {};
        WeekDays.countingSort(days);
        assertArrayEquals(new int[]{}, days);
    }

    @ParameterizedTest
    @MethodSource("testData")
    void testCountingSort(int[] days, int[] expected) {
        WeekDays.countingSort(days);
        assertArrayEquals(expected, days);
    }

    @Test
    void testStableOrderOfLessons() {
        WeekDays.Lesson[] lessons = {
            new WeekDays.Lesson(2, "Математика"),
            new WeekDays.Lesson(1, "История"),
            new WeekDays.Lesson(2, "Физика"),
            new WeekDays.Lesson(1, "Русский язык")
        };

        WeekDays.stableCountingSort(lessons);

        assertArrayEquals(new String[]{"История", "Русский язык", "Математика", "Физика"},
            new String[]{lessons[0].name, lessons[1].name, lessons[2].name, lessons[3].name});
    }

    @Test
    void testInvalidDay() {
        int[] days = {1, 8, 3};
        assertThrows(IllegalArgumentException.class, () -> WeekDays.countingSort(days));
    }

    static Stream<Arguments> testData() {
        return Stream.of(
            Arguments.of(new int[]{7, 2, 7, 1}, new int[]{1, 2, 7, 7}),
            Arguments.of(new int[]{3, 3, 5, 1}, new int[]{1, 3, 3, 5}),
            Arguments.of(new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 2, 3, 4, 5, 6, 7}),
            Arguments.of(new int[]{7, 7, 7, 7}, new int[]{7, 7, 7, 7}),
            Arguments.of(new int[]{1, 7, 1, 7, 4}, new int[]{1, 1, 4, 7, 7})
        );
    }
}
