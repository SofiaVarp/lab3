package org.example.packaged;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PackagedProductTest {
    private static class TestItem implements PackagedProduct {
        private final Packaging packaging;
        private final double netWeight;
        TestItem(Packaging packaging, double netWeight) {
            this.packaging = packaging;
            this.netWeight = netWeight;
        }
        @Override
        public Packaging getPackaging() {
            return packaging;
        }
        @Override
        public String getName() {
            return "Тест";
        }
        @Override
        public double getNetWeight() {
            return netWeight;
        }
    }

    private Packaging packaging;
    private TestItem item;
    private TestItem otherPackagingName;
    private TestItem otherPackagingWeight;

    @BeforeEach
    void setUp() {
        packaging = new Packaging("Коробка", 0.5);
        item = new TestItem(packaging, 2.0);
        otherPackagingName = new TestItem(new Packaging("Пакет", 0.5), 2.0);
        otherPackagingWeight = new TestItem(new Packaging("Коробка", 0.6), 2.0);
    }

    @Test
    void getPackaging() {
        assertEquals(packaging, item.getPackaging());
    }

    @Test
    void netWeight() {
        assertEquals(2.0, item.getNetWeight());
    }

    @Test
    void grossWeight() {
        assertEquals(2.5, item.getGrossWeight());
    }

    @Test
    void weightlessPackaging() {
        TestItem withFilm = new TestItem(new Packaging("Плёнка", 0), 2.0);
        assertEquals(2.0, withFilm.getGrossWeight());
    }

    @Test
    void differentPackagingName() {
        assertNotEquals(item, otherPackagingName);
    }

    @Test
    void differentPackagingWeight() {
        assertNotEquals(item, otherPackagingWeight);
    }

    @Test
    void hashCodeIsStable() {
        assertEquals(item.hashCode(), item.hashCode());
    }

    @Test
    void getNameComesFromSubclass() {
        assertEquals("Тест", item.getName());
    }

}
