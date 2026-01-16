package org.yamendez.unit_converter.units.length;

public class Kilometer implements ILength{
    public double toMillimeter(float kilome) {
        return kilome * 1e+6;
    }

    public double toCentimeter(float kilome) {
        return kilome * 100000;
    }

    public double toMeter(float kilome) {
        return kilome * 1000;
    }

    public double toKilometer(float kilome) {
        return kilome;
    }

    public double toInch(float kilome) {
        return kilome * 39370;
    }

    public double toFoot(float kilome) {
        return kilome * 3281;
    }

    public double toYard(float kilome) {
        return kilome * 1094;
    }

    public double toMile(float kilome) {
        return kilome / 1.609;
    }
}
