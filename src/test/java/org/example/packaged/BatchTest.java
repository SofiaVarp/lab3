package org.example.packaged;
import org.example.product.PieceProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BatchTest {
    private PieceProduct apple;
    private Packaging box;
    private Packaging bag;
    private PackagedPieceProduct packedApple;
    private PackagedPieceProduct packedApples;
    private Batch batch;
    private Batch sameBatch;

    @BeforeEach
    void setUp() {
        apple = new PieceProduct("Яблоко", "Красное", 0.2);
        box = new Packaging("Ящик", 0.5);
        bag = new Packaging("Пакет", 0.1);
        packedApple = new PackagedPieceProduct(apple, 10, box);
        packedApples = new PackagedPieceProduct(apple, 5, bag);
        batch = new Batch("Фрукты", packedApple, packedApples);
        sameBatch = new Batch("Фрукты", new PackagedPieceProduct(new PieceProduct("Яблоко", "Красное", 0.2), 10, new Packaging("Ящик", 0.5)), new PackagedPieceProduct(new PieceProduct("Яблоко", "Красное", 0.2), 5, new Packaging("Пакет", 0.1)));
    }

    @Test
    void createBatch() {
        assertEquals("Фрукты", batch.getDescription());
        assertArrayEquals(new PackagedProduct[]{packedApple, packedApples}, batch.getItems());
    }

    @Test
    void emptyBatch() {
        Batch empty = new Batch("Пустая партия");
        assertEquals("Пустая партия", empty.getDescription());
        assertEquals(0, empty.getItems().length);
        assertEquals(0, empty.getTotalWeight(), 1e-9);
    }

    @Test
    void nullDescription() {
        assertThrows(IllegalArgumentException.class, () -> new Batch(null, packedApple));
    }

    @Test
    void equalBatches() {
        assertEquals(batch, sameBatch);
    }

    @Test
    void totalWeight() {
        assertEquals(3.6, batch.getTotalWeight());
    }

    @Test
    void equalBatchesAreDifferentObjects() {
        assertNotSame(batch, sameBatch);
    }

    @Test
    void toStringFormat() {
        assertEquals(
                "Batch{description='Фрукты', items=[" + packedApple + ", " + packedApples + "]}", batch.toString()
        );
    }
}
