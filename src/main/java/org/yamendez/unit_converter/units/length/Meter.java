package org.yamendez.unit_converter.units.length;

public class Meter implements ILength{
    public double toMillimeter(float meter) {
        return meter * 1000;
    }

    public double toCentimeter(float meter) {
        return meter * 100;
    }

    public double toMeter(float meter) {
        return meter;
    }

    public double toKilometer(float  meter) {
        return meter / 1000;
    }

    public double toInch(float meter) {
        return meter * 39.37;
    }

    public double toFoot(float meter) {
        return meter * 3.281;
    }

    public double toYard(float meter) {
        return meter * 1.094;
    }

    public double toMile(float meter) {
        return meter / 1609;
    }
}
