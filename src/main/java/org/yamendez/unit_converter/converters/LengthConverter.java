package org.yamendez.unit_converter.converters;

import org.yamendez.unit_converter.units.length.*;

public class LengthConverter {
    public static double fromMillimeter(String toLength, double toValue, float fromValue) {
        switch (toLength) {
            case "centimeter" -> {
                toValue = Millimeter.toCentimeter(fromValue);
            }
            case "meter" -> {
                toValue = Millimeter.toMeter(fromValue);
            }
            case "kilometer" -> {
                toValue = Millimeter.toKilometer(fromValue);
            }
            case "inch" -> {
                toValue = Millimeter.toInch(fromValue);
            }
            case "foot" -> {
                toValue = Millimeter.toFoot(fromValue);
            }
            case "yard" -> {
                toValue = Millimeter.toYard(fromValue);
            }
            case "mile" -> {
                toValue = Millimeter.toMile(fromValue);
            }
        }
        return toValue;
    }

    public static double fromCentimeter(String toLength, double toValue, float fromValue) {
        switch (toLength) {
            case "millimeter" -> {
                toValue = Centimeter.toMillimeter(fromValue);
            }
            case "meter" -> {
                toValue = Centimeter.toMeter(fromValue);
            }
            case "kilometer" -> {
                toValue = Centimeter.toKilometer(fromValue);
            }
            case "inch" -> {
                toValue = Centimeter.toInch(fromValue);
            }
            case "foot" -> {
                toValue = Centimeter.toFoot(fromValue);
            }
            case "yard" -> {
                toValue = Centimeter.toYard(fromValue);
            }
            case "mile" -> {
                toValue = Centimeter.toMile(fromValue);
            }
        }
        return toValue;
    }

    public static double fromMeter(String toLength, double toValue, float fromValue) {
        switch (toLength) {
            case "millimeter" -> {
                toValue = Meter.toMillimeter(fromValue);
            }
            case "centimeter" -> {
                toValue = Meter.toCentimeter(fromValue);
            }
            case "kilometer" -> {
                toValue = Meter.toKilometer(fromValue);
            }
            case "inch" -> {
                toValue = Meter.toInch(fromValue);
            }
            case "foot" -> {
                toValue = Meter.toFoot(fromValue);
            }
            case "yard" -> {
                toValue = Meter.toYard(fromValue);
            }
            case "mile" -> {
                toValue = Meter.toMile(fromValue);
            }
        }
        return  toValue;
    }

    public static double fromKilometer(String toLength, double toValue, float fromValue) {
        switch (toLength) {
            case "millimeter" -> {
                toValue = Kilometer.toMillimeter(fromValue);
            }
            case "centimeter" -> {
                toValue = Kilometer.toCentimeter(fromValue);
            }
            case "meter" -> {
                toValue = Kilometer.toMeter(fromValue);
            }
            case "inch" -> {
                toValue = Kilometer.toInch(fromValue);
            }
            case "foot" -> {
                toValue = Kilometer.toFoot(fromValue);
            }
            case "yard" -> {
                toValue = Kilometer.toYard(fromValue);
            }
            case "mile" -> {
                toValue = Kilometer.toMile(fromValue);
            }
        }
        return  toValue;
    }

    public static double fromInch(String toLength, double toValue, float fromValue) {
        switch (toLength) {
            case "millimeter" -> {
                toValue = Inch.toMillimeter(fromValue);
            }
            case "centimeter" -> {
                toValue = Inch.toCentimeter(fromValue);
            }
            case "meter" -> {
                toValue = Inch.toMeter(fromValue);
            }
            case "kilometer" -> {
                toValue = Inch.toKilometer(fromValue);
            }
            case "foot" -> {
                toValue = Inch.toFoot(fromValue);
            }
            case "yard" -> {
                toValue = Inch.toYard(fromValue);
            }
            case "mile" -> {
                toValue = Inch.toMile(fromValue);
            }
        }
        return  toValue;
    }
}
