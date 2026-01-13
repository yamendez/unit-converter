package org.yamendez.unit_converter.units.length;

public class Millimeter {
    public static double toCentimeter(float milli) {
        return milli / 10;
    }

    public static double toMeter(float milli) {
        return milli / 1000;
    }

    public static double toKilometer(float milli) {
        return milli / 1e+6;
    }

    public static double toInch(float milli) {
        return milli / 25.4f;
    }

    public static double toFoot(float milli) {
        return milli / 304.8f;
    }

    public static double toYard(float milli) {
        return milli / 914.4f;
    }

    public static double toMile(float milli) {
        return milli / 1.609e+6;
    }
}
