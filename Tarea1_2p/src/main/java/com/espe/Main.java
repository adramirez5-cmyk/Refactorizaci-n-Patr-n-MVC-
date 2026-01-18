package com.espe;

import com.espe.Task.controller.GradeController;
import com.espe.Task.model.GradeManager;
import com.espe.Task.view.MainFrame;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            MainFrame view = new MainFrame();
            GradeManager model = new GradeManager();
            new GradeController(model, view);
            view.setVisible(true);

        });
    }
}
