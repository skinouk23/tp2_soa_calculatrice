package com.cinema.service;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService(name = "CalculatriceService", targetNamespace = "http://service.cinema.com/")
public interface ICalculatrice {
    @WebMethod(operationName = "addition")
    double somme(@WebParam(name = "a") double a, @WebParam(name = "b") double b);

    @WebMethod(operationName = "multiplication")
    double multiplication(@WebParam(name = "a") double a, @WebParam(name = "b") double b);

    @WebMethod(operationName = "division")
    double division(@WebParam(name = "a") double a, @WebParam(name = "b") double b);

    @WebMethod(operationName = "soustraction")
    double soustraction(@WebParam(name = "a") double a, @WebParam(name = "b") double b);
}