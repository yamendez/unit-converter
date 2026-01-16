package org.yamendez.unit_converter.units.length;

public class Inch {
    public static double toMillimeter(float inch) {
        return inch * 25.4;
    }

    public static double toCentimeter(float inch) {
        return inch * 2.54;
    }

    public static double toMeter(float inch) {
        return inch / 39.37;
    }

    public static double toKilometer(float inch) {
        return inch / 39370;
    }

    public static double toFoot(float inch) {
        return inch / 12;
    }

    public static double toYard(float inch) {
        return inch / 36;
    }

    public static double toMile(float inch) {
        return inch / 63360;
    }
}
