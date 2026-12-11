import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringReverserTest {
    @Test
    void reversesNormalString() {
        assertEquals("olleh", StringReverser.reverse("hello"));
    }

    @Test
    void keepsSpacesAndSymbols() {
        assertEquals("!dlrow olleh", StringReverser.reverse("hello world!"));
    }

    @Test
    void handlesEmptyString() {
        assertEquals("", StringReverser.reverse(""));
    }

    @Test
    void handlesOneCharacter() {
        assertEquals("A", StringReverser.reverse("A"));
    }

    @Test
    void rejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> StringReverser.reverse(null));
    }
}
