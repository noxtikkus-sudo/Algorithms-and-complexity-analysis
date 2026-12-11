import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringHashTableTest {
    @Test
    void putsGetsAndUpdatesValue() {
        StringHashTable table = new StringHashTable();
        table.put("apple", "red");
        assertEquals("red", table.get("apple"));
        table.put("apple", "green");
        assertEquals("green", table.get("apple"));
        assertEquals(1, table.size());
    }

    @Test
    void handlesCollisionsAndRemovesElementsFromChain() {
        StringHashTable table = new StringHashTable();
        // Строки Aa и BB имеют одинаковый hashCode в Java.
        table.put("Aa", "one");
        table.put("BB", "two");
        table.put("AaAa", "three");
        assertEquals("one", table.get("Aa"));
        assertEquals("two", table.get("BB"));
        assertEquals("three", table.get("AaAa"));
        assertTrue(table.remove("BB"));
        assertFalse(table.containsKey("BB"));
        assertEquals("one", table.get("Aa"));
        assertEquals("three", table.get("AaAa"));
    }

    @Test
    void returnsNullForMissingKey() {
        StringHashTable table = new StringHashTable();
        assertNull(table.get("missing"));
        assertFalse(table.containsKey("missing"));
        assertFalse(table.remove("missing"));
    }

    @Test
    void resizesAndKeepsAllValues() {
        StringHashTable table = new StringHashTable();
        for (int i = 0; i < 100; i++) {
            table.put("key" + i, "value" + i);
        }
        assertEquals(100, table.size());
        for (int i = 0; i < 100; i++) {
            assertEquals("value" + i, table.get("key" + i));
        }
    }

    @Test
    void removesFirstMiddleAndLastChainElements() {
        StringHashTable table = new StringHashTable();
        table.put("Aa", "1");
        table.put("BB", "2");
        table.put("AaAa", "3");
        assertTrue(table.remove("AaAa"));
        assertTrue(table.remove("BB"));
        assertTrue(table.remove("Aa"));
        assertEquals(0, table.size());
    }
}
