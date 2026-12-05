package org.example.packaged;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PackagingTest {
    private Packaging packaging;
    @BeforeEach
    void setUp() {
        packaging = new Packaging("Коробка", 0.5);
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

}
