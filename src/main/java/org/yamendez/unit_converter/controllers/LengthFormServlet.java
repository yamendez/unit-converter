package org.yamendez.unit_converter.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.yamendez.unit_converter.converters.Millimeter;

import java.io.IOException;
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
        float toValue=0f;
        double value = 0d;
        switch (fromLength) {
            case "millimeter" -> {
                if(toLength.equals("centimeter")) {
                    toValue = Millimeter.toCentimeter(fromValue);
                }
                if(toLength.equals("meter")) {
                    toValue = Millimeter.toMeter(fromValue);
                }
                if(toLength.equals("kilometer")) {
                    value = Millimeter.toKilometer(fromValue);
                }
                if(toLength.equals("inch")) {
                    toValue = Millimeter.toInch(fromValue);
                }
                if(toLength.equals("foot")) {
                    toValue = Millimeter.toFoot(fromValue);
                }
                if(toLength.equals("yard")) {
                    toValue = Millimeter.toYard(fromValue);
                }
                if(toLength.equals("mile")) {
                    value = Millimeter.toMile(fromValue);
                }
            }
            case "centimeter" -> {

            }
        }
        req.setAttribute("fromValue", fromValue);
        if(fromLength.equals("millimeter") && (toLength.equals("kilometer") || toLength.equals("mile"))) {
            req.setAttribute("result", value);
        }else {
            req.setAttribute("result", toValue);
        }
        req.setAttribute("selectedLength1", fromLength);
        req.setAttribute("selectedLength2", toLength);

        req.setAttribute("unitList", lengthUnits);
        getServletContext().getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
