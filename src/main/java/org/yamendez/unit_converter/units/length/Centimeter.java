package org.yamendez.unit_converter.units.length;

public class Centimeter implements ILength {
    public double toMillimeter(float centi) {
        return centi * 10;
    }

    public double toCentimeter(float centi) {
        return centi;
    }

    public double toMeter(float centi) {
        return centi / 100;
    }

    public double toKilometer(float centi) {
        return centi / 100000;
    }

    public double toInch(float centi) {
        return centi / 2.54;
    }

    public double toFoot(float centi) {
        return centi / 30.48;
    }

    public double toYard(float centi) {
        return centi / 91.44;
    }

    public double toMile(float centi) {
        return centi / 160900;
    }
}
