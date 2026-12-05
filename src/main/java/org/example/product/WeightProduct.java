package org.example.product;

public class WeightProduct extends Product {
    public WeightProduct(String title, String description) {
        super(title, description);
    }

    @Override
    public String toString() {
        return "WeightProduct{" +
                "title='" + getTitle() + '\'' +
                ", description='" + getDescription() + '\'' +
                '}';
    }
}
