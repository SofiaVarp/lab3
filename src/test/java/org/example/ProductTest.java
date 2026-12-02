package org.example;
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
}
