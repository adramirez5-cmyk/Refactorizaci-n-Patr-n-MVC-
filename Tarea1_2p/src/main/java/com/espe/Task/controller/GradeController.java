package com.espe.Task.controller;
import com.espe.Task.excepciones.ValidarException;
import com.espe.Task.model.ICalculable;
import com.espe.Task.view.MainFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class GradeController implements ActionListener {

    private final ICalculable model;
    private final MainFrame view;

    public GradeController(ICalculable model, MainFrame view) {
        this.model = model;
        this.view = view;
        this.view.getBtnCalculate().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = view.getN1();
            double n2 = view.getN2();
            double n3 = view.getN3();

            double avg = model.calculateAverage(n1, n2, n3);
            String status = model.determineStatus(avg);

            view.setAverage(avg);
            view.setStatus(status);


        } catch (ValidarException ex) {
            view.showError(ex.getMessage());

        } catch (NumberFormatException ex) {
            view.showError("Debe ingresar solo valores numericos");

        }
    }
}
