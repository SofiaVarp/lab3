package org.example;
import java.util.Arrays;
import java.util.Objects;

public class PackagedSet extends PackagedProductParent {
    private final PackagedProductParent[] items;

    public PackagedSet(Packaging packaging, PackagedProductParent... items) {
        super(packaging);
        if (items == null) {
            throw new IllegalArgumentException("Массив элементов набора не может быть null");
        }
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                throw new IllegalArgumentException("Элемент набора с индексом " + i + " равен null");
            }
        }
        this.items = items.clone();
    }

    @Override
    public double getNetWeight() {
        double sum = 0;
        for (PackagedProductParent item : items) {
            sum += item.getGrossWeight();
        }
        return sum;
    }

    public int getItemsCount() {
        return items.length;
    }

    public PackagedProductParent getItem(int i) {
        return items[i];
    }

    @Override
    public String getName() {
        return getPackaging().getName();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PackagedSet that = (PackagedSet) o;
        return Objects.deepEquals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), Arrays.hashCode(items));
    }

    @Override
    public String toString() {
        return "PackagedSet{" +
                "items=" + Arrays.toString(items) +
                '}';
    }
}

