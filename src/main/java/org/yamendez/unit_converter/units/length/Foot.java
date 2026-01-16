package org.yamendez.unit_converter.units.length;

public class Foot implements ILength {
    public double toMillimeter(float foot) {
        return foot * 304.8;
    }

    public double toCentimeter(float foot) {
        return foot * 30.48;
    }

    public double toMeter(float foot) {
        return foot / 3.281;
    }

    public double toKilometer(float foot) {
        return foot / 3281;
    }

    public double toInch(float foot) {
        return foot * 12;
    }

    public double toFoot(float foot) {
        return foot;
    }

    public double toYard(float foot) {
        return foot / 3;
    }

    public double toMile(float foot) {
        return foot / 5280;
    }
}
