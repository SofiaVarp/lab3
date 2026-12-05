package org.example.packaged;

public interface PackagedProduct {
    Packaging getPackaging();
    String getName();
    double getNetWeight();
    default double getGrossWeight(){
        return getPackaging().getWeight() + getNetWeight();
    }
}
