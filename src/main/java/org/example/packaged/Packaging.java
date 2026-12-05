package org.example.packaged;

import java.util.Objects;

public class Packaging {
    private String name;
    private double weight;

    public Packaging(String name, double weight) {
        if (name==null){
            throw new IllegalArgumentException("Имя не может быть null");
        }
        if (weight<0 || Double.isInfinite(weight)||Double.isNaN(weight)){
            throw new IllegalArgumentException("Некорректное значение веса");
        }
        this.name = name;
        this.weight=weight;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Packaging packaging = (Packaging) o;
        return Double.compare(weight, packaging.weight) == 0 && Objects.equals(name, packaging.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, weight);
    }

    @Override
    public String toString() {
        return "Packaging{" +
                "name='" + name + '\'' +
                ", weight=" + weight +
                '}';
    }
}
