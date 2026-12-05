package org.example.product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    private Product product;
    private Product sameProduct;
    private Product otherTitle;
    private Product otherDescription;

    @BeforeEach
    void setUp() {
        product = new Product("Кока-кола","Без сахара");
        sameProduct = new Product("Кока-кола","Без сахара");
        otherTitle = new Product("Фанта","Без сахара");
        otherDescription = new Product("Кока-кола","С сахаром");
    }

    @Test
    void makeProduct() {
        assertEquals("Кока-кола", product.getTitle());
        assertEquals("Без сахара", product.getDescription());
    }

    @Test
    void equalProducts() {
        assertEquals(product, sameProduct);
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
    void equalProductsHaveEqualHashCodes() {
        assertEquals(product.hashCode(), sameProduct.hashCode());
    }

    @Test
    void toStringFormat() {
        assertEquals("Product{title='Кока-кола', description='Без сахара'}", product.toString());
    }
}
