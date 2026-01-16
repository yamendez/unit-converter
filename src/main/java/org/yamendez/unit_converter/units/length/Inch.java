package org.yamendez.unit_converter.units.length;

public class Inch implements ILength {
    public double toMillimeter(float inch) {
        return inch * 25.4;
    }

    public double toCentimeter(float inch) {
        return inch * 2.54;
    }

    public double toMeter(float inch) {
        return inch / 39.37;
    }

    public double toKilometer(float inch) {
        return inch / 39370;
    }

    public double toInch(float inch) {
        return inch;
    }

    public double toFoot(float inch) {
        return inch / 12;
    }

    public double toYard(float inch) {
        return inch / 36;
    }

    public double toMile(float inch) {
        return inch / 63360;
    }
}
