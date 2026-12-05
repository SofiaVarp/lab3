package org.example.packaged;

import org.example.product.PieceProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PackagedSetTest {

    private PieceProduct apple;
    private Packaging box;
    private PackagedPieceProduct packedApple;
    private PackagedPieceProduct packedApples;
    private PackagedSet set;

    @BeforeEach
    void setUp() {
        apple = new PieceProduct("Яблоко", "Красное", 0.2);
        box = new Packaging("Ящик", 0.5);
        packedApple = new PackagedPieceProduct(apple, 10, box);
        packedApples = new PackagedPieceProduct(apple, 5, box);
        set = new PackagedSet(box, packedApple, packedApples);
    }

    @Test
    void createPackagedSet() {
        assertEquals(box, set.getPackaging());
        assertEquals(2, set.getItemsCount());
    }

    @Test
    void getNetWeight() {
        assertEquals(4.0, set.getNetWeight(), 1e-9);
    }

    @Test
    void getGrossWeight() {
        assertEquals(4.5, set.getGrossWeight(), 1e-9);
    }

    @Test
    void getItemsCount() {
        assertEquals(2, set.getItemsCount());
    }

    @Test
    void getItem() {
        assertSame(packedApple, set.getItem(0));
        assertSame(packedApples, set.getItem(1));
    }

    @Test
    void getName() {
        assertEquals("Ящик", set.getName());
    }

    @Test
    void emptySet() {
        PackagedSet empty = new PackagedSet(box);

        assertEquals(0, empty.getItemsCount());
        assertEquals(0, empty.getNetWeight(), 1e-9);
        assertEquals(0.5, empty.getGrossWeight(), 1e-9);
    }

    @Test
    void nullItems() {
        PackagedProduct[] items = null;

        assertThrows(IllegalArgumentException.class,
                () -> new PackagedSet(box, items));
    }

    @Test
    void nullItem() {
        assertThrows(IllegalArgumentException.class,
                () -> new PackagedSet(box, packedApple, null));
    }

    @Test
    void equalSets() {
        PackagedSet sameSet = new PackagedSet(
                new Packaging("Ящик", 0.5),
                new PackagedPieceProduct(new PieceProduct("Яблоко", "Красное", 0.2), 10,
                        new Packaging("Ящик", 0.5)),
                new PackagedPieceProduct(new PieceProduct("Яблоко", "Красное", 0.2), 5,
                        new Packaging("Ящик", 0.5))
        );

        assertEquals(set, sameSet);
    }

    @Test
    void differentSets() {
        PackagedSet otherSet = new PackagedSet(box, packedApple);
        assertNotEquals(set, otherSet);
    }

    @Test
    void equalSetsHaveEqualHashCodes() {
        PackagedSet sameSet = new PackagedSet(new Packaging("Ящик", 0.5), packedApple, packedApples);
        assertEquals(set.hashCode(), sameSet.hashCode());
    }
}
