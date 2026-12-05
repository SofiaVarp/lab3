package org.example.product;
import java.util.Objects;

public class Product {
    private final String title;
    private final String description;

    public Product(String title, String description) {
        if (title==null){
            throw new IllegalArgumentException("Название не может быть null");
        }
        if (description==null){
            throw new IllegalArgumentException("Описание не может быть null");
        }
        this.title=title;
        this.description=description;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Product{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(title, product.title) && Objects.equals(description, product.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, description);
    }
}
