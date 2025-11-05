package com.cinema.service.impl;

import com.cinema.service.ICalculatrice;
import javax.jws.WebService;

@WebService(
        serviceName = "CalculatriceService",
        portName = "CalculatricePort",
        targetNamespace = "http://service.cinema.com/",
        endpointInterface = "com.cinema.service.ICalculatrice"
)
public class CalculatriceImpl implements ICalculatrice {

    @Override
    public double somme(double a, double b) {
        return a + b;
    }

    @Override
    public double multiplication(double a, double b) {
        return a * b;
    }

    @Override
    public double division(double a, double b) {
        if (b == 0) throw new IllegalArgumentException("Division par zéro");
        return a / b;
    }

    @Override
    public double soustraction(double a, double b) {
        return a - b;
    }
}