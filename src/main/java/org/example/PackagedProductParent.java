package org.example;
import java.util.Objects;

public abstract class PackagedProductParent {
    private final Packaging packaging;

    public PackagedProductParent(Packaging packaging) {
        if (packaging == null){
            throw new IllegalArgumentException("Упаковка не может быть null");
        }
        this.packaging = packaging;
    }

    public Packaging getPackaging() {
        return packaging;
    }

    public abstract String getName();
    public abstract double getNetWeight();

    public double getGrossWeight(){
        return packaging.getWeight() + getNetWeight();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PackagedProductParent that = (PackagedProductParent) o;
        return Objects.equals(packaging, that.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(packaging);
    }

    @Override
    public String toString() {
        return "PackagedProductParent{" +
                "packaging=" + packaging +
                '}';
    }
}
