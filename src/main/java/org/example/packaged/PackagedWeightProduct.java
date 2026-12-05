package org.example.packaged;
import org.example.product.WeightProduct;

import java.util.Objects;

public class PackagedWeightProduct extends WeightProduct implements PackagedProduct {
    private final Packaging packaging;;
    private final double weight;

    public PackagedWeightProduct(WeightProduct product, double weight, Packaging packaging) {
        super(checked(product).getTitle(), product.getDescription());
        if (packaging == null) {
            throw new IllegalArgumentException("Упаковка не может быть null");
        }
        if (Double.isNaN(weight) || Double.isInfinite(weight) || weight < 0) {
            throw new IllegalArgumentException("Некорректная масса товара: " + weight);
        }
        this.packaging = packaging;
        this.weight = weight;
    }

    private static WeightProduct checked(WeightProduct product){
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        return product;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public Packaging getPackaging() {
        return packaging;
    }

    @Override
    public String getName() {
        return getTitle();
    }

    @Override
    public double getNetWeight() {
        return weight;
    }


    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PackagedWeightProduct that = (PackagedWeightProduct) o;
        return Double.compare(weight, that.weight) == 0 && Objects.equals(packaging, that.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), weight, packaging);
    }

    @Override
    public String toString() {
        return "PackagedWeightProduct{" +
                "title='" + getTitle() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", weight=" + weight +
                ", packaging=" + packaging +
                '}';
    }
}

