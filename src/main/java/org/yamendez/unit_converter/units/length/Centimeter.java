package org.yamendez.unit_converter.units.length;

public class Centimeter {
    public static double toMillimeter(float centi) {
        return centi * 10;
    }

    public static double toMeter(float centi) {
        return centi / 100;
    }

    public static double toKilometer(float centi) {
        return centi / 100000;
    }

    public static double toInch(float centi) {
        return centi / 2.54;
    }

    public static double toFoot(float centi) {
        return centi / 30.48;
    }

    public static double toYard(float centi) {
        return centi / 91.44;
    }

    public static double toMile(float centi) {
        return centi / 160900;
    }
}
