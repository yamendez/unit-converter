package org.yamendez.unit_converter.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.yamendez.unit_converter.converters.LengthConverter;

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
        double toValue= fromValue;
        switch (fromLength) {
            case "millimeter" -> {
                toValue = LengthConverter.fromMillimeter(toLength, toValue, fromValue);

            }
            case "centimeter" -> {
                toValue = LengthConverter.fromCentimeter(toLength, toValue, fromValue);
            }
            case "meter" -> {
                toValue = LengthConverter.fromMeter(toLength, toValue, fromValue);
            }
            case "kilometer" -> {
                toValue = LengthConverter.fromKilometer(toLength, toValue, fromValue);
            }
            case "inch" -> {
                toValue = LengthConverter.fromInch(toLength, toValue, fromValue);
            }
        }
        req.setAttribute("fromValue", fromValue);
        BigDecimal bd;
        bd = new BigDecimal(toValue);
        bd = bd.setScale(8, RoundingMode.HALF_UP);

        req.setAttribute("result", bd.doubleValue());
        req.setAttribute("selectedLength1", fromLength);
        req.setAttribute("selectedLength2", toLength);
        req.setAttribute("unitList", lengthUnits);

        getServletContext().getRequestDispatcher("/index.jsp").forward(req, resp);
    }




}
