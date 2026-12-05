package org.example.product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WeightProductTest {
    private WeightProduct product;
    private WeightProduct sameProduct;
    private WeightProduct otherTitle;
    private WeightProduct otherDescription;

    @BeforeEach
    void setUp() {
        product = new WeightProduct("Сахар", "Белый песок");
        sameProduct = new WeightProduct("Сахар", "Белый песок");
        otherTitle = new WeightProduct("Соль", "Белый песок");
        otherDescription = new WeightProduct("Сахар", "Тростниковый");
    }

    @Test
    void makeWeightProduct() {
        assertEquals("Сахар", product.getTitle());
        assertEquals("Белый песок", product.getDescription());
    }

    @Test
    void nullTitle() {
        assertThrows(IllegalArgumentException.class, () -> new WeightProduct(null, "Описание"));
    }

    @Test
    void nullDescription() {
        assertThrows(IllegalArgumentException.class, () -> new WeightProduct("Сахар", null));
    }
    @Test
    void toStringFormat() {
        assertEquals("WeightProduct{title='Сахар', description='Белый песок'}", product.toString());
    }

    @Test
    void toStringEmptyFields() {
        WeightProduct empty = new WeightProduct("", "");
        assertEquals("WeightProduct{title='', description=''}", empty.toString());
    }

    @Test
    void equalHashCodes() {
        assertEquals(product.hashCode(), sameProduct.hashCode());
    }

    @Test
    void differentDescription() {
        assertNotEquals(product, otherDescription);
    }

    @Test
    void differentPieceMass() {
        assertNotEquals(product, otherTitle);
    }

}
