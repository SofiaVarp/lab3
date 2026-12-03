package org.example;
import java.util.Objects;

public class PackagedPieceProduct extends PackagedProductParent{
    private final PieceProduct product;
    private final int count;

    public PackagedPieceProduct(PieceProduct product, int count, Packaging packaging) {
        super(packaging);
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        if (count < 0) {
            throw new IllegalArgumentException("Количество штук не может быть отрицательным: " + count);
        }
        this.product = product;
        this.count = count;
    }

    public PieceProduct getProduct() {
        return product;
    }

    public int getCount() {
        return count;
    }
    @Override
    public String getName(){
        return product.getTitle();
    }

    @Override
    public double getNetWeight() {
        return count * product.getPieceMass();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PackagedPieceProduct that = (PackagedPieceProduct) o;
        return count == that.count && Objects.equals(product, that.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), product, count);
    }

    @Override
    public String toString() {
        return "PackagedPieceProduct{" +
                "product=" + product +
                ", count=" + count +
                '}';
    }
}
