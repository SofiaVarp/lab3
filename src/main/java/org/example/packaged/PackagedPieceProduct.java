package org.example.packaged;
import org.example.product.PieceProduct;

import java.util.Objects;

public class PackagedPieceProduct extends PieceProduct implements PackagedProduct {
    private final Packaging packaging;
    private final int count;

    public PackagedPieceProduct(PieceProduct product, int count, Packaging packaging) {
        super(checked(product).getTitle(), product.getDescription(), product.getPieceMass());
        if (packaging == null) {
            throw new IllegalArgumentException("Упаковка не может быть null");
        }
        if (count < 0) {
            throw new IllegalArgumentException("Количество штук не может быть отрицательным: " + count);
        }
        this.packaging = packaging;
        this.count = count;
    }

    private static PieceProduct checked(PieceProduct product) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        return product;
    }

    public int getCount() {
        return count;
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
        return count * getPieceMass();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PackagedPieceProduct that = (PackagedPieceProduct) o;
        return count == that.count && Objects.equals(packaging, that.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), count, packaging);
    }

    @Override
    public String toString() {
        return "PackagedPieceProduct{" +
                "title='" + getTitle() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", pieceMass=" + getPieceMass() +
                ", count=" + count +
                ", packaging=" + packaging +
                '}';
    }
}
