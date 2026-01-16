package org.yamendez.unit_converter.units.length;

public class Kilometer {
    public static double toMillimeter(float kilome) {
        return kilome * 1e+6;
    }

    public static double toCentimeter(float kilome) {
        return kilome * 100000;
    }

    public static double toMeter(float kilome) {
        return kilome * 1000;
    }

    public static double toInch(float kilome) {
        return kilome * 39370;
    }

    public static double toFoot(float kilome) {
        return kilome * 3281;
    }

    public static double toYard(float kilome) {
        return kilome * 1094;
    }

    public static double toMile(float kilome) {
        return kilome / 1.609;
    }
}
