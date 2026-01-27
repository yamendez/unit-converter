package org.yamendez.unit_converter.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConvertService {
    // values relative to 1 meter
    private final Map<String, Double> LENGTH_UNITS = new HashMap<>(){{
        put("millimeter", 0.001);
        put("centimeter", 0.01);
        put("meter", 1.0);
        put("kilometer", 1000.0);
        put("inch", 0.0254);
        put("foot", 0.3048);
        put("yard", 0.9144);
        put("mile", 1609.34);
    }};

    // values relative to 1 gram
    private final Map<String, Double> WEIGHT_UNITS = new HashMap<>() {{
        put("milligram", 0.001);
        put("gram", 1.0);
        put("kilogram", 1000.0);
        put("ounce", 28.3495);
        put("pound", 453.592);
    }};

    private final List<String> TEMPERATURE_UNITS = List.of("celsius", "kelvin", "fahrenheit");

    public double convertLength(String from, String to, double value) {
        double valueInMeter = value * LENGTH_UNITS.get(from);
        return valueInMeter / LENGTH_UNITS.get(to);
    }

    public double convertWeight(String from, String to, double value) {
        double valueInGram = value * WEIGHT_UNITS.get(from);
        return valueInGram / WEIGHT_UNITS.get(to);
    }

    public Double convertTemperature(String from, String to, double value) {
        Double celsius = null;
        switch (from) {
            case "celsius" -> {
                celsius = value;
            }
            case "fahrenheit" -> {
                celsius = (value - 32) * 5/9;
            }
            case "kelvin" -> {
                celsius = value - 273.15;
            }
        }

        switch (to) {
            case "celsius" -> {
                return celsius;
            }
            case "fahrenheit" -> {
                return  (celsius * ((double) 9 /5)) + 32;
            }
            case "kelvin" -> {
                return celsius + 273.15;
            }
        }
        return null;
    }

}
