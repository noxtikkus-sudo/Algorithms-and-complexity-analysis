import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RabinKarpSearchTest {
    @Test
    void findsPatternFromAssignmentExample() {
        assertTrue(RabinKarpSearch.contains("ababa", "aba"));
    }

    @Test
    void returnsFalseWhenPatternIsMissing() {
        assertFalse(RabinKarpSearch.contains("abcdef", "xyz"));
    }

    @Test
    void returnsFalseWhenPatternIsLonger() {
        assertFalse(RabinKarpSearch.contains("abc", "abcd"));
    }

    @Test
    void findsPatternAtEnd() {
        assertTrue(RabinKarpSearch.contains("xxabc", "abc"));
    }

    @Test
    void handlesWholeTextAndEmptyPattern() {
        assertTrue(RabinKarpSearch.contains("hello", "hello"));
        assertTrue(RabinKarpSearch.contains("hello", ""));
    }
}
