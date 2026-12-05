package org.example.packaged;

import java.util.Arrays;
import java.util.Objects;

public class PackagedSet implements PackagedProduct {
    private final PackagedProduct[] items;
    private final Packaging packaging;

    public PackagedSet(Packaging packaging, PackagedProduct... items) {
        if (packaging == null) {
            throw new IllegalArgumentException("Упаковка не может быть null");
        }
        if (items == null) {
            throw new IllegalArgumentException("Массив элементов набора не может быть null");
        }
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                throw new IllegalArgumentException("Элемент набора с индексом " + i + " равен null");
            }
        }
        this.packaging = packaging;
        this.items = items.clone();
    }
    @Override
    public Packaging getPackaging() {
        return packaging;
    }
    @Override
    public double getNetWeight() {
        double sum = 0;
        for (PackagedProduct item : items) {
            sum += item.getGrossWeight();
        }
        return sum;
    }

    public int getItemsCount() {
        return items.length;
    }

    public PackagedProduct getItem(int i) {
        return items[i];
    }

    @Override
    public String getName() {
        return packaging.getName();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PackagedSet that = (PackagedSet) o;
        return Objects.equals(packaging, that.packaging) && Objects.deepEquals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(packaging, Arrays.hashCode(items));
    }

    @Override
    public String toString() {
        return "PackagedSet{" +
                "packaging=" + packaging +
                ", items=" + Arrays.toString(items) +
                '}';
    }
}

