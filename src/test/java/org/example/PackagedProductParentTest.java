package org.example;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PackagedProductParentTest {
    private static class TestItem extends PackagedProductParent {
        private final double netWeight;
        TestItem(Packaging packaging, double netWeight) {
            super(packaging);
            this.netWeight = netWeight;
        }
        @Override
        public double getNetWeight() {
            return netWeight;
        }
        @Override
        public String getName() {
            return "Тест";
        }
    }

    private Packaging packaging;
    private TestItem item;
    private TestItem sameItem;
    private TestItem otherPackagingName;
    private TestItem otherPackagingWeight;

    @BeforeEach
    void setUp() {
        packaging = new Packaging("Коробка", 0.5);
        item = new TestItem(packaging, 2.0);
        sameItem = new TestItem(new Packaging("Коробка", 0.5), 2.0);
        otherPackagingName = new TestItem(new Packaging("Пакет", 0.5), 2.0);
        otherPackagingWeight = new TestItem(new Packaging("Коробка", 0.6), 2.0);
    }

    @Test
    void getPackaging() {
        assertEquals(packaging, item.getPackaging());
    }

    @Test
    void nullPackaging() {
        assertThrows(IllegalArgumentException.class, () -> new TestItem(null, 1));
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
    void equalItems() {
        assertEquals(item, sameItem);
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
    void toStringFormat() {
        assertEquals("PackagedProductParent{packaging=Packaging{name='Коробка', weight=0.5}}", item.toString());
    }

    @Test
    void getNameComesFromSubclass() {
        assertEquals("Тест", item.getName());
    }

}
