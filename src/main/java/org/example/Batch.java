package org.example;
import java.util.Arrays;
import java.util.Objects;

public class Batch {
    private final String description;
    private final PackagedProductParent[] items;

    public Batch(String description, PackagedProductParent... items) {
        if (description == null) {
            throw new IllegalArgumentException("Описание партии не может быть null");
        }
        if (items == null) {
            throw new IllegalArgumentException("Массив товаров партии не может быть null");
        }
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                throw new IllegalArgumentException("Товар партии с индексом " + i + " равен null");
            }
        }
        this.description = description;
        this.items = items.clone();
    }

    public PackagedProductParent[] getItems() {
        return items;
    }

    public int getItemsCount() {
        return items.length;
    }

    public PackagedProductParent getItem(int i) {
        return items[i];
    }

    public String getDescription() {
        return description;
    }

    public double getTotalWeight() {
        double sum = 0;
        for (PackagedProductParent item : items) {
            sum += item.getGrossWeight();
        }
        return sum;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Batch batch = (Batch) o;
        return Objects.equals(description, batch.description) && Objects.deepEquals(items, batch.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, Arrays.hashCode(items));
    }

    @Override
    public String toString() {
        return "Batch{" +
                "description='" + description + '\'' +
                ", items=" + Arrays.toString(items) +
                '}';
    }
}
