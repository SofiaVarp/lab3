package org.example.filter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EndStringFilterTest {

    private String text;
    private EndStringFilter filter;

    @BeforeEach
    void setUp() {
        text = "Мама мыла раму";
        filter = new EndStringFilter("раму");
    }

    @Test
    void exampleFromTask() {
        EndStringFilter filter2 = new EndStringFilter("мыла");
        assertTrue(filter.apply(text));
        assertFalse(filter2.apply(text));
    }

    @Test
    void getPattern() {
        assertEquals("раму", filter.getPattern());
    }

    @Test
    void nullPattern() {
        assertThrows(IllegalArgumentException.class, () -> {
            new EndStringFilter(null);
        });
    }

    @Test
    void emptyPattern() {
        EndStringFilter empty = new EndStringFilter("");
        assertTrue(empty.apply(text));
        assertTrue(empty.apply(""));
    }

    @Test
    void nullString() {
        assertFalse(filter.apply(null));
    }

    @Test
    void isFilter() {
        assertTrue(filter instanceof Filter);
    }
}
