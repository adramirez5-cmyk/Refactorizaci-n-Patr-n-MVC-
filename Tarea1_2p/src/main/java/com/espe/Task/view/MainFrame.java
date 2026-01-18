package com.espe.Task.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JTextField txtN1, txtN2, txtN3;
    private JLabel lblResult, lblStatus;
    private JButton btnCalculate;

    public MainFrame() {
        setTitle("Calculadora de Promedios");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
        setResizable(false);
    }

    private void initComponents() {
        setLayout(new GridLayout(6, 2, 5, 5));

        add(new JLabel("    Nota 1:"));
        txtN1 = new JTextField();
        add(txtN1);

        add(new JLabel("    Nota 2:"));
        txtN2 = new JTextField();
        add(txtN2);

        add(new JLabel("    Nota 3:"));
        txtN3 = new JTextField();
        add(txtN3);

        btnCalculate = new JButton("Calcular");
        add(btnCalculate);

        lblResult = new JLabel("-");
        add(lblResult);

        lblStatus = new JLabel("-");
        add(lblStatus);
    }

    public double getN1() {
        return Double.parseDouble(txtN1.getText());
    }

    public double getN2() {
        return Double.parseDouble(txtN2.getText());
    }

    public double getN3() {
        return Double.parseDouble(txtN3.getText());
    }

    public void setAverage(double avg) {
        lblResult.setText("Promedio: " + avg);
    }

    public void setStatus(String status) {
        lblStatus.setText("Estado: " + status);
    }

    public JButton getBtnCalculate() {
        return btnCalculate;
    }

    public void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
