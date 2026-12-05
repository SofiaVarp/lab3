package org.example.packaged;
import org.example.product.PieceProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PackagedPieceProductTest {
    private PieceProduct apple;
    private Packaging box;
    private PackagedPieceProduct packed;
    private PackagedPieceProduct samePacked;
    private PackagedPieceProduct otherCount;
    private PackagedPieceProduct otherPackagingName;
    private PackagedPieceProduct otherPackagingWeight;

    @BeforeEach
    void setUp() {
        apple = new PieceProduct("Яблоко", "Красное", 0.2);
        box = new Packaging("Ящик", 0.5);
        packed = new PackagedPieceProduct(apple, 10, box);
        samePacked = new PackagedPieceProduct(new PieceProduct("Яблоко", "Красное", 0.2), 10, new Packaging("Ящик", 0.5));
        otherCount = new PackagedPieceProduct(apple, 11, box);
        otherPackagingName = new PackagedPieceProduct(apple, 10, new Packaging("Мешок", 0.5));
        otherPackagingWeight = new PackagedPieceProduct(apple, 10, new Packaging("Ящик", 0.6));
    }

    @Test
    void makePackedPieceProduct() {
        assertEquals(10, packed.getCount());
        assertEquals(box, packed.getPackaging());
    }

    @Test
    void getName() {
        assertEquals("Яблоко", packed.getName());
    }

    @Test
    void netWeight() {
        assertEquals(2.0, packed.getNetWeight());
    }

    @Test
    void grossWeight() {
        assertEquals(2.5, packed.getGrossWeight());
    }

    @Test
    void nullProduct() {
        assertThrows(IllegalArgumentException.class, () -> {new PackagedPieceProduct(null, 10, box);});
    }

    @Test
    void nullPackaging() {
        assertThrows(IllegalArgumentException.class, () -> {new PackagedPieceProduct(apple, 10, null);});
    }

    @Test
    void equalPackedProducts() {
        assertEquals(packed, samePacked);
    }

    @Test
    void equalDifferentObjects() {
        assertNotSame(packed, samePacked);
    }

    @Test
    void packedEqualsItself() {
        assertTrue(packed.equals(packed));
    }

    @Test
    void differentCount() {
        assertNotEquals(packed, otherCount);
    }

    @Test
    void differentPackagingName() {
        assertNotEquals(packed, otherPackagingName);
    }

    @Test
    void differentPackagingWeight() {
        assertNotEquals(packed, otherPackagingWeight);
    }

    @Test
    void hashCodeIsStable() {
        assertEquals(packed.hashCode(), packed.hashCode());
    }

    @Test
    void toStringFormat() {
        assertEquals("PackagedPieceProduct{title='Яблоко', description='Красное', pieceMass=0.2, " + "count=10, packaging=Packaging{name='Ящик', weight=0.5}}", packed.toString());
    }
}
