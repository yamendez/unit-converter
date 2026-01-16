package org.yamendez.unit_converter.units.length;

public class Millimeter implements ILength {
    public double toMillimeter(float milli) {
        return milli;
    }

    public double toCentimeter(float milli) {
        return milli / 10;
    }

    public double toMeter(float milli) {
        return milli / 1000;
    }

    public double toKilometer(float milli) {
        return milli / 1e+6;
    }

    public double toInch(float milli) {
        return milli / 25.4f;
    }

    public double toFoot(float milli) {
        return milli / 304.8f;
    }

    public double toYard(float milli) {
        return milli / 914.4f;
    }

    public double toMile(float milli) {
        return milli / 1.609e+6;
    }
}
