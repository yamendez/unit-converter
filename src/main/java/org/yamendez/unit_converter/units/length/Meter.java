package org.yamendez.unit_converter.units.length;

public class Meter {
    public static double toMillimeter(float meter) {
        return meter * 1000;
    }

    public static double toCentimeter(float meter) {
        return meter * 100;
    }

    public static double toKilometer(float  meter) {
        return meter / 1000;
    }

    public static double toInch(float meter) {
        return meter * 39.37;
    }

    public static double toFoot(float meter) {
        return meter * 3.281;
    }

    public static double toYard(float meter) {
        return meter * 1.094;
    }

    public static double toMile(float meter) {
        return meter / 1609;
    }
}
