package org.example.filter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UppercaseFilterTest {
    private String text;
    private BeginStringFilter filter;

    @BeforeEach
    void setUp() {
        text = "Мама мыла раму";
        filter = new BeginStringFilter("Мама");
    }

    @Test
    void exampleFromTask() {
        assertTrue(filter.apply(text));
        assertFalse(filter.apply("мама мыла раму"));
    }

    @Test
    void emptyString() {
        assertFalse(filter.apply(""));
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