package org.yamendez.unit_converter.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.yamendez.unit_converter.converters.TempConverter;
import org.yamendez.unit_converter.units.temperature.Celsius;
import org.yamendez.unit_converter.units.temperature.Fahrenheit;
import org.yamendez.unit_converter.units.temperature.ITemp;
import org.yamendez.unit_converter.units.temperature.Kelvin;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

@WebServlet("/temperature")
public class TempFormServlet extends HttpServlet {
    private final List<String> tempUnits = Arrays.asList("celsius", "fahrenheit","kelvin");
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("unitList", tempUnits);
        getServletContext().getRequestDispatcher("/temperature.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fromTemp = req.getParameter("fromTemp");
        String toTemp = req.getParameter("toTemp");
        float fromValue = Float.parseFloat(req.getParameter("fromUnit"));

        double toValue = 0;
        final ITemp t = getiTemp(fromTemp);
        toValue = TempConverter.convert(toTemp, toValue, fromValue, t);

        req.setAttribute("fromValue", fromValue);
        BigDecimal bd;
        bd = new BigDecimal(toValue);
        bd = bd.setScale(8, RoundingMode.HALF_UP);

        req.setAttribute("result", bd.doubleValue());
        req.setAttribute("selectedFromTemp", fromTemp);
        req.setAttribute("selectedToTemp", toTemp);
        req.setAttribute("unitList", tempUnits);
        getServletContext().getRequestDispatcher("/temperature.jsp").forward(req, resp);
    }

    private static ITemp getiTemp(String fromTemp) {
        ITemp t = null;
        switch (fromTemp) {
            case "celsius" -> {
                t = new Celsius();
            }
            case "fahrenheit" -> {
                t = new Fahrenheit();
            }
            case "kelvin" -> {
                t = new Kelvin();
            }
        }
        return t;
    }
}
