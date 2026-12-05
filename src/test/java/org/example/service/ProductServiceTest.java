package org.example.service;
import org.example.filter.BeginStringFilter;
import org.example.packaged.*;
import org.example.product.PieceProduct;
import org.example.product.WeightProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {
    private PackagedWeightProduct sugar;
    private PackagedWeightProduct salt;
    private PackagedPieceProduct apples;
    private PackagedSet gift;
    private PackagedSet grocery;
    private PackagedSet bigBox;

    @BeforeEach
    void setUp() {
        sugar = new PackagedWeightProduct(new WeightProduct("Сахар", "Белый песок"), 2.5, new Packaging("Коробка", 0.5));
        salt = new PackagedWeightProduct(new WeightProduct("Соль", "Крупная"), 1.0, new Packaging("Пакет", 0.1));
        apples = new PackagedPieceProduct(new PieceProduct("Яблоко", "Красное", 0.2), 10, new Packaging("Ящик", 1));
        gift = new PackagedSet(new Packaging("Подарок", 0.3), sugar, apples);
        grocery = new PackagedSet(new Packaging("Бакалея", 0.2), sugar, salt);
        bigBox = new PackagedSet(new Packaging("Большая коробка", 1), gift, salt);
    }

    @Test
    void countSingleMatch() {
        Batch batch = new Batch("Партия", sugar, salt, apples);
        assertEquals(1, ProductService.countByFilter(batch, new BeginStringFilter("Сах")));
    }

    @Test
    void countEmptyBatch() {
        Batch batch = new Batch("Пустая партия");
        assertEquals(0, ProductService.countByFilter(batch, new BeginStringFilter("С")));
    }

    @Test
    void countByFilterDeep() {
        Batch batch = new Batch("Партия", gift);
        assertEquals(1, ProductService.countByFilterDeep(batch, new BeginStringFilter("Сах")));
        assertEquals(1, ProductService.countByFilterDeep(batch, new BeginStringFilter("Под")));
    }
    @Test
    void deepNoMatches() {
        Batch batch = new Batch("Партия", gift, bigBox);
        assertEquals(0, ProductService.countByFilterDeep(batch, new BeginStringFilter("Ананас")));
    }

    @Test
    void checkAllWeighted() {
        assertTrue(ProductService.checkAllWeighted(new Batch("Партия", sugar, salt)));
        assertFalse(ProductService.checkAllWeighted(new Batch("Партия", sugar, apples)));
    }

    @Test
    void checkWeightedSets() {
        assertTrue(ProductService.checkAllWeighted(new Batch("Партия", grocery)));
        assertFalse(ProductService.checkAllWeighted(new Batch("Партия", gift)));
    }

    @Test
    void nullCheck(){
        Batch batch = new Batch("Партия", sugar);
        assertThrows(IllegalArgumentException.class,
                () -> ProductService.countByFilter(null, new BeginStringFilter("С")));
        assertThrows(IllegalArgumentException.class,
                () -> ProductService.countByFilter(batch, null));
        assertThrows(IllegalArgumentException.class,
                () -> ProductService.countByFilterDeep(null, new BeginStringFilter("С")));
        assertThrows(IllegalArgumentException.class,
                () -> ProductService.countByFilterDeep(batch, null));
        assertThrows(IllegalArgumentException.class,
                () -> ProductService.checkAllWeighted(null));

    }
}
