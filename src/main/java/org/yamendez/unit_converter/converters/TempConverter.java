package org.yamendez.unit_converter.converters;

import org.yamendez.unit_converter.units.temperature.ITemp;

public class TempConverter {
    public static double convert(String toTemp, double toValue, float fromValue, ITemp t) {
        switch (toTemp) {
            case "celsius" -> {
                toValue = t.toCelsius(fromValue);
            }
            case "fahrenheit" -> {
                toValue = t.toFahrenheit(fromValue);
            }
            case "kelvin" -> {
                toValue = t.toKelvin(fromValue);
            }
        }
        return toValue;
    }
}
