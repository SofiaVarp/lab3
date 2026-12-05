package org.example.product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PieceProductTest {
    private PieceProduct product;
    private PieceProduct sameProduct;
    private PieceProduct otherTitle;
    private PieceProduct otherDescription;
    private PieceProduct otherPieceMass;

    @BeforeEach
    void setUp() {
        product = new PieceProduct("Яблоко", "Красное", 0.2);
        sameProduct = new PieceProduct("Яблоко", "Красное", 0.2);
        otherTitle = new PieceProduct("Груша", "Красное", 0.2);
        otherDescription = new PieceProduct("Яблоко", "Зелёное", 0.2);
        otherPieceMass = new PieceProduct("Яблоко", "Красное", 0.3);
    }

    @Test
    void makePieceProduct() {
        assertEquals("Яблоко", product.getTitle());
        assertEquals("Красное", product.getDescription());
        assertEquals(0.2, product.getPieceMass());
    }

    @Test
    void emptyText() {
        PieceProduct empty = new PieceProduct("", "", 1);
        assertEquals("", empty.getTitle());
        assertEquals("", empty.getDescription());
    }

    @Test
    void nullTitle() {
        assertThrows(IllegalArgumentException.class, () -> {new PieceProduct(null, "Красное", 0.2);});
    }

    @Test
    void nullDescription() {
        assertThrows(IllegalArgumentException.class, () -> {new PieceProduct("Яблоко", null, 0.2);});
    }

    @Test
    void negativePieceMass() {
        assertThrows(IllegalArgumentException.class, () -> {new PieceProduct("Яблоко", "Красное", -0.1);});
    }

    @Test
    void nanPieceMass() {
        assertThrows(IllegalArgumentException.class, () -> {new PieceProduct("Яблоко", "Красное", Double.NaN);});
    }

    @Test
    void equalsIsSymmetric() {
        assertTrue(product.equals(sameProduct));
        assertTrue(sameProduct.equals(product));
    }

    @Test
    void differentTitle() {
        assertNotEquals(product, otherTitle);
    }

    @Test
    void differentDescription() {
        assertNotEquals(product, otherDescription);
    }

    @Test
    void differentPieceMass() {
        assertNotEquals(product, otherPieceMass);
    }

    @Test
    void notEqualToNull() {
        assertFalse(product.equals(null));
    }

    @Test
    void notEqualToOtherClass() {
        assertFalse(product.equals("Яблоко"));
    }

    @Test
    void equalProductsHaveEqualHashCodes() {
        assertEquals(product.hashCode(), sameProduct.hashCode());
    }
}
