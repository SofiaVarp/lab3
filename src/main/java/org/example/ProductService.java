package org.example;

public class ProductService {
    public static int countByFilter(Batch batch, Filter filter){
        if (batch == null) {
            throw new IllegalArgumentException("Партия не может быть null");
        }
        if (filter == null) {
            throw new IllegalArgumentException("Фильтр не может быть null");
        }
        int count = 0;
        for (int i = 0; i < batch.getItemsCount(); i++) {
            if (filter.apply(batch.getItem(i).getName())) {
                count++;
            }
        }
        return count;
    }

    private static boolean containsMatch(PackagedProductParent item, Filter filter) {
        if (filter.apply(item.getName())) {
            return true;
        }
        if (item instanceof PackagedSet set) {
            for (int i = 0; i < set.getItemsCount(); i++) {
                if (containsMatch(set.getItem(i), filter)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int countByFilterDeep(Batch batch, Filter filter) {
        if (batch == null) {
            throw new IllegalArgumentException("Партия не может быть null");
        }
        if (filter == null) {
            throw new IllegalArgumentException("Фильтр не может быть null");
        }
        int count =0;
        for (int i = 0; i < batch.getItemsCount(); i++) {
            if (containsMatch(batch.getItem(i), filter)) {
                count++;
            }
        }
        return count;
    }

    private static boolean isWeighted(PackagedProductParent item) {
        if (item instanceof PackedWeightProduct) {
            return true;
        }
        if (item instanceof PackagedSet set) {
            for (int i = 0; i < set.getItemsCount(); i++) {
                if (!isWeighted(set.getItem(i))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean checkAllWeighted(Batch batch) {
        if (batch == null) {
            throw new IllegalArgumentException("Партия не может быть null");
        }
        for (int i = 0; i < batch.getItemsCount(); i++) {
            if (!isWeighted(batch.getItem(i))) {
                return false;
            }
        }
        return true;
    }
}
