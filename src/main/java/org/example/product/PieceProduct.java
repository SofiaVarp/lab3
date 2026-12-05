package org.example.product;

import java.util.Objects;

public class PieceProduct extends Product {
    private double pieceMass;
    public PieceProduct(String name, String description, double pieceMass){
        super(name, description);
        if(pieceMass<0 || Double.isInfinite(pieceMass)||Double.isNaN(pieceMass)){
            throw new IllegalArgumentException("Некорректное значение веса");
        }
        this.pieceMass=pieceMass;
    }

    public double getPieceMass() {
        return pieceMass;
    }

    @Override
    public String toString() {
        return "PieceProduct{" +
                "pieceMass=" + pieceMass +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PieceProduct that = (PieceProduct) o;
        return Double.compare(pieceMass, that.pieceMass) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), pieceMass);
    }
}
