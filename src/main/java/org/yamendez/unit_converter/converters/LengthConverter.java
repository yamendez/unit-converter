package org.yamendez.unit_converter.converters;

import org.yamendez.unit_converter.units.length.*;

public class LengthConverter {

    public static double convert(String toLength, double toValue, float fromValue, ILength l) {
        switch (toLength) {
            case "millimeter" -> {
                //assert length != null;
                toValue = l.toMillimeter(fromValue);
            }
            case "centimeter" -> {
                toValue = l.toCentimeter(fromValue);
            }
            case "meter" -> {
                toValue = l.toMeter(fromValue);
            }
            case "kilometer" -> {
                toValue = l.toKilometer(fromValue);
            }
            case "inch" -> {
                toValue = l.toInch(fromValue);
            }
            case "foot" -> {
                toValue = l.toFoot(fromValue);
            }
            case "yard" -> {
                toValue = l.toYard(fromValue);
            }
            case "mile" -> {
                toValue = l.toMile(fromValue);
            }
        }
        return toValue;
    }
}
