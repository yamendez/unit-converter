package org.yamendez.unit_converter.converters;

import org.yamendez.unit_converter.units.weight.*;

public class WeightConverter {
    public static double convert(String toLength, double toValue, float fromValue, IWeight w) {
        switch (toLength) {
            case "milligram" -> {
                toValue = w.toMilligram(fromValue);
            }
            case "gram" -> {
                toValue = w.toGram(fromValue);
            }
            case "kilogram" -> {
                toValue = w.toKilogram(fromValue);
            }
            case "ounce" -> {
                toValue = w.toOunce(fromValue);
            }
            case "pound" -> {
                toValue = w.toPound(fromValue);
            }
        }
        return toValue;
    }
}
