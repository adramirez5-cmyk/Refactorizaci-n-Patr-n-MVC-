package com.espe.Task.model;
import com.espe.Task.excepciones.ValidarException;

public class GradeManager implements ICalculable {

    @Override
    public double calculateAverage(double n1, double n2, double n3) throws ValidarException {

            validateGrade(n1);
            validateGrade(n2);
            validateGrade(n3);

            return (n1 + n2 + n3) / 3.0;
    }

    private void validateGrade(double grade) throws ValidarException {
        if (grade < 0 || grade > 10) {
            throw new ValidarException(
                    "Las notas deben estar entre 0 y el 10"
            );
        }
    }

    @Override
    public String determineStatus(double average) {
        return average >= 7.0 ? "Aprobado" : "Reprobado";
    }
}