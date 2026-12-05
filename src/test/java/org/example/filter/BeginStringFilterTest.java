package org.example.filter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BeginStringFilterTest {
    private String text;
    private BeginStringFilter filter;

    @BeforeEach
    void setUp() {
        text = "Мама мыла раму";
        filter = new BeginStringFilter("Мама");
    }

    @Test
    void exampleFromTask() {
        BeginStringFilter filter2 = new BeginStringFilter("мыла");
        assertTrue(filter.apply(text));
        assertFalse(filter2.apply(text));
    }

    @Test
    void getPattern() {
        assertEquals("Мама", filter.getPattern());
    }

    @Test
    void nullPattern() {
        assertThrows(IllegalArgumentException.class, () -> {new BeginStringFilter(null);});
    }

    @Test
    void emptyPattern(){
        BeginStringFilter empty = new BeginStringFilter("");
        assertTrue(empty.apply(text));
        assertTrue(empty.apply(""));
    }

    @Test
    void isFilter() {
        assertTrue(filter instanceof Filter);
    }
}
