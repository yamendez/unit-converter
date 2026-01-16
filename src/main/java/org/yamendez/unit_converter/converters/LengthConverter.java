package org.yamendez.unit_converter.converters;

import org.yamendez.unit_converter.units.length.*;

public class LengthConverter {
//    public static double fromMillimeter(String toLength, double toValue, float fromValue) {
//        switch (toLength) {
//            case "centimeter" -> {
//                toValue = Millimeter.toCentimeter(fromValue);
//            }
//            case "meter" -> {
//                toValue = Millimeter.toMeter(fromValue);
//            }
//            case "kilometer" -> {
//                toValue = Millimeter.toKilometer(fromValue);
//            }
//            case "inch" -> {
//                toValue = Millimeter.toInch(fromValue);
//            }
//            case "foot" -> {
//                toValue = Millimeter.toFoot(fromValue);
//            }
//            case "yard" -> {
//                toValue = Millimeter.toYard(fromValue);
//            }
//            case "mile" -> {
//                toValue = Millimeter.toMile(fromValue);
//            }
//        }
//        return toValue;
//    }

    public static double convert(String toLength, double toValue, float fromValue, ILength l) {
        final ILength length = getLengthUnit(l);

        assert length != null;

        switch (toLength) {
            case "millimeter" -> {
                //assert length != null;
                toValue = length.toMillimeter(fromValue);
            }
            case "centimeter" -> {
                toValue = length.toCentimeter(fromValue);
            }
            case "meter" -> {
                toValue = length.toMeter(fromValue);
            }
            case "kilometer" -> {
                toValue = length.toKilometer(fromValue);
            }
            case "inch" -> {
                toValue = length.toInch(fromValue);
            }
            case "foot" -> {
                toValue = length.toFoot(fromValue);
            }
            case "yard" -> {
                toValue = length.toYard(fromValue);
            }
            case "mile" -> {
                toValue = length.toMile(fromValue);
            }
        }
        return toValue;
    }

    private static ILength getLengthUnit(ILength l) {
        ILength length = null;

        if(l instanceof Centimeter) {
            length = new Centimeter();
        }
        if(l instanceof Millimeter) {
            length = new Millimeter();
        }
        if(l instanceof Meter) {
            length = new Meter();
        }
        if(l instanceof Kilometer) {
            length = new Kilometer();
        }
        if(l instanceof Inch) {
            length = new Inch();
        }
        if(l instanceof Foot) {
            length = new Foot();
        }
        if(l instanceof Yard) {
            length = new Yard();
        }
        if(l instanceof Mile) {
            length = new Mile();
        }
        return length;
    }

}
