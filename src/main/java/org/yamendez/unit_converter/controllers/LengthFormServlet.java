package org.yamendez.unit_converter.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.yamendez.unit_converter.converters.LengthConverter;
import org.yamendez.unit_converter.units.length.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

@WebServlet("/length")
public class LengthFormServlet extends HttpServlet {
    private final List<String> lengthUnits = Arrays.asList("millimeter","centimeter","meter",
            "kilometer","inch","foot","yard","mile");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("unitList", lengthUnits);
        getServletContext().getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fromLength = req.getParameter("fromLength");
        String toLength = req.getParameter("toLength");
        float fromValue = Float.parseFloat(req.getParameter("fromUnit"));
        double toValue= 0;
        final ILength l = getiLength(fromLength);
        toValue = LengthConverter.convert(toLength, toValue, fromValue, l);

        req.setAttribute("fromValue", fromValue);
        BigDecimal bd;
        bd = new BigDecimal(toValue);
        bd = bd.setScale(8, RoundingMode.HALF_UP);

        req.setAttribute("result", bd.doubleValue());
        req.setAttribute("selectedFromLength", fromLength);
        req.setAttribute("selectedToLength", toLength);
        req.setAttribute("unitList", lengthUnits);

        getServletContext().getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    private static ILength getiLength(String fromLength) {
        ILength l = null;
        switch (fromLength) {
            case "millimeter" -> {
                l = new Millimeter();
            }
            case "centimeter" -> {
                l = new Centimeter();
            }
            case "meter" -> {
                l = new Meter();
            }
            case "kilometer" -> {
                l = new Kilometer();
            }
            case "inch" -> {
                l = new Inch();
            }
            case "foot" -> {
                l = new Foot();
            }
            case "yard" -> {
                l = new Yard();
            }
            case "mile" -> {
                l = new Mile();
            }
        }
        return l;
    }
}
