package com.espe.Task.model;
import com.espe.Task.excepciones.ValidarException;

public interface ICalculable {

    double calculateAverage(double n1, double n2, double n3) throws ValidarException;

    String determineStatus(double average);
}
