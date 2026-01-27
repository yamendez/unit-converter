package org.yamendez.unit_converter.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.yamendez.unit_converter.services.ConvertService;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

@WebServlet("/weight")
public class WeightFormServlet extends HttpServlet {
    private final List<String> weightUnits = Arrays.asList("milligram","gram","kilogram","ounce","pound");
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("unitList", weightUnits);
        getServletContext().getRequestDispatcher("/weight.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fromWeight = req.getParameter("fromWeight");
        String toWeight = req.getParameter("toWeight");
        float fromValue = Float.parseFloat(req.getParameter("fromUnit"));

        ConvertService service = new ConvertService();
        double toValue = service.convertWeight(fromWeight, toWeight, fromValue);

        req.setAttribute("fromValue", fromValue);
        BigDecimal bd;
        bd = new BigDecimal(toValue);
        bd = bd.setScale(8, RoundingMode.HALF_UP);

        req.setAttribute("result", bd.doubleValue());
        req.setAttribute("selectedWeightFrom", fromWeight);
        req.setAttribute("selectedWeightTo", toWeight);
        req.setAttribute("unitList", weightUnits);

        getServletContext().getRequestDispatcher("/weight.jsp").forward(req, resp);
    }

}
