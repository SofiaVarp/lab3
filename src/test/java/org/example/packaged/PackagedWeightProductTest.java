package org.example.packaged;

import org.example.product.WeightProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PackagedWeightProductTest {

    private WeightProduct product;
    private WeightProduct sameProduct;
    private WeightProduct otherTitle;
    private WeightProduct otherDescription;

    @BeforeEach
    void setUp() {
        product = new WeightProduct("Яблоко", "Красное");
        sameProduct = new WeightProduct("Яблоко", "Красное");
        otherTitle = new WeightProduct("Груша", "Красное");
        otherDescription = new WeightProduct("Яблоко", "Зелёное");
    }

    @Test
    void createWeightProduct() {
        assertEquals("Яблоко", product.getTitle());
        assertEquals("Красное", product.getDescription());
    }

    @Test
    void getTitle() {
        assertEquals("Яблоко", product.getTitle());
    }

    @Test
    void getDescription() {
        assertEquals("Красное", product.getDescription());
    }

    @Test
    void equalProducts() {
        assertEquals(product, sameProduct);
    }

    @Test
    void equalProductsAreDifferentObjects() {
        assertNotSame(product, sameProduct);
    }

    @Test
    void productEqualsItself() {
        assertEquals(product, product);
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
    void notEqualToNull() {
        assertNotEquals(null, product);
    }

    @Test
    void notEqualToOtherClass() {
        assertNotEquals(product, "Яблоко");
    }

    @Test
    void equalProductsHaveEqualHashCodes() {
        assertEquals(product.hashCode(), sameProduct.hashCode());
    }

    @Test
    void hashCodeIsStable() {
        assertEquals(product.hashCode(), product.hashCode());
    }

    @Test
    void toStringFormat() {
        assertEquals("WeightProduct{title='Яблоко', description='Красное'}", product.toString()
        );
    }

    @Test
    void toStringWithDifferentValues() {
        WeightProduct pear = new WeightProduct("Груша", "Зелёная");
        assertEquals("WeightProduct{title='Груша', description='Зелёная'}", pear.toString()
        );
    }
}