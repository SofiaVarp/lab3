package org.example;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PackagingTest {
    private Packaging packaging;
    private Packaging samePackaging;
    private Packaging otherName;
    private Packaging otherWeight;
    @BeforeEach
    void setUp() {
        packaging = new Packaging("Коробка", 0.5);
        samePackaging = new Packaging("Коробка", 0.5);
        otherName = new Packaging("Пакет", 0.5);
        otherWeight = new Packaging("Коробка", 0.6);
    }

    @Test
    void baseParametrs(){
        assertEquals(packaging.getName(), "Коробка");
        assertEquals(packaging.getWeight(),0.5);
    }

    @Test
    void zeroWeight() {
        Packaging zero = new Packaging("Пакет", 0);
        assertEquals(0, zero.getWeight());
    }

    @Test
    void emptyName() {
        Packaging empty = new Packaging("", 1);
        assertEquals("", empty.getName());
    }

    @Test
    void bigWeight() {
        Packaging big = new Packaging("Коробка большая", 1000000.5);
        assertEquals(1000000.5, big.getWeight());
    }

    @Test
    void nullName() {
        assertThrows(IllegalArgumentException.class, () -> {new Packaging(null, 1);});
    }

    @Test
    void negativeWeight() {
        assertThrows(IllegalArgumentException.class, () -> {new Packaging("Коробка", -0.1);});
    }

    @Test
    void nanWeight() {
        assertThrows(IllegalArgumentException.class, () -> {new Packaging("Коробка", Double.NaN);});
    }

    @Test
    void equalPackagings() {
        assertEquals(packaging, samePackaging);
    }

    @Test
    void differentName() {
        assertNotEquals(packaging, otherName);
    }

    @Test
    void differentWeight() {
        assertNotEquals(packaging, otherWeight);
    }

    @Test
    void toStringFormat() {
        assertEquals("Packaging{name='Коробка', weight=0.5}", packaging.toString());
    }

    @Test
    void equalHash() {
        assertEquals(packaging.hashCode(), samePackaging.hashCode());
    }
}
