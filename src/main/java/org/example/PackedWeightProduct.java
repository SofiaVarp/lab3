package org.example;
import java.util.Objects;

public class PackedWeightProduct extends PackagedProductParent {
    private final WeightProduct product;
    private final double weight;

    public PackedWeightProduct(Packaging packaging, WeightProduct product, double weight) {
        super(packaging);
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        if (Double.isNaN(weight) || Double.isInfinite(weight) || weight < 0) {
            throw new IllegalArgumentException("Некорректная масса товара: " + weight);
        }
        this.product = product;
        this.weight = weight;
    }

    public WeightProduct getProduct() {
        return product;
    }

    public double getWeight() {
        return weight;
    }
    @Override
    public String getName(){
        return product.getTitle();
    }

    @Override
    public double getNetWeight() {
        return weight;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PackedWeightProduct that = (PackedWeightProduct) o;
        return Double.compare(weight, that.weight) == 0 && Objects.equals(product, that.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), product, weight);
    }

    @Override
    public String toString() {
        return "PackedWeightProduct{" +
                "product=" + product +
                ", weight=" + weight +
                '}';
    }
}

