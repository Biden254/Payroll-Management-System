package com.example.payrollsystem;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {
    @FXML private TextField tfEmployerName, tfEmpRef, tfEmpName, tfEmpAddress, tfPostCode, tfICW, tfBasicSalary, tfOvertime, tfGrossPay, tfPensionablePay, tfNetPay;
    @FXML private TextField tfPayDate, tfNINumber, tfTax, tfPension, tfStudentLoan, tfNIPayment, tfTaxablePay, tfDeductions;
    @FXML private ComboBox<String> cbTaxPeriod, cbTaxCode, cbNICode;
    @FXML private TextArea taPayslip;
    @FXML private Button btnNetWages, btnPaySlip, btnReset, btnExit;

    @FXML
    private void initialize() {
        cbTaxPeriod.getItems().addAll("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12");
        cbTaxCode.getItems().addAll("1257L", "BR", "D0", "D1", "NT");
        cbNICode.getItems().addAll("A", "B", "C", "H", "J", "M", "Z");
    }

    // --- 1. NET WAGES CALCULATION ---
    @FXML
    private void handleNetWages() {
        double basicSalary   = parseDoubleSafe(tfBasicSalary.getText());
        double overtime      = parseDoubleSafe(tfOvertime.getText());
        double icw           = parseDoubleSafe(tfICW.getText());
        double tax           = parseDoubleSafe(tfTax.getText());
        double pension       = parseDoubleSafe(tfPension.getText());
        double studentLoan   = parseDoubleSafe(tfStudentLoan.getText());
        double niPayment     = parseDoubleSafe(tfNIPayment.getText());

        double grossPay = basicSalary + overtime + icw;
        double totalDeductions = tax + pension + studentLoan + niPayment;
        double netPay = grossPay - totalDeductions;

        tfGrossPay.setText(String.format("%.2f", grossPay));
        tfDeductions.setText(String.format("%.2f", totalDeductions));
        tfNetPay.setText(String.format("%.2f", netPay));
        tfTaxablePay.setText(String.format("%.2f", grossPay));
        tfPensionablePay.setText(String.format("%.2f", grossPay));
    }

    // --- 2. RESET BUTTON LOGIC ---
    @FXML
    private void handleReset() {
        // Create an array of all text fields to clear them efficiently
        TextField[] allFields = {
                tfEmployerName, tfEmpRef, tfEmpName, tfEmpAddress, tfPostCode,
                tfICW, tfBasicSalary, tfOvertime, tfGrossPay, tfPensionablePay,
                tfNetPay, tfPayDate, tfNINumber, tfTax, tfPension,
                tfStudentLoan, tfNIPayment, tfTaxablePay, tfDeductions
        };

        for (TextField field : allFields) {
            field.clear();
        }

        // Clear ComboBoxes
        cbTaxPeriod.getSelectionModel().clearSelection();
        cbTaxCode.getSelectionModel().clearSelection();
        cbNICode.getSelectionModel().clearSelection();

        // Clear Payslip
        taPayslip.clear();
    }

    // --- 3. PAY SLIP BUTTON LOGIC ---
    @FXML
    private void handlePaySlip() {
        String receipt = String.format(
                "          %-20s\n" +
                        "====================================\n" +
                        "Emp No:  %-15s Date: %-10s\n" +
                        "Name:    %-15s\n" +
                        "====================================\n" +
                        "Basic Salary:    £%-10s\n" +
                        "Overtime:        £%-10s\n" +
                        "Gross Pay:       £%-10s\n" +
                        "------------------------------------\n" +
                        "Tax Paid:        £%-10s\n" +
                        "NI Payment:      £%-10s\n" +
                        "Total Deduct:    £%-10s\n" +
                        "====================================\n" +
                        "NET PAY:         £%-10s\n" +
                        "====================================",
                tfEmployerName.getText(),
                tfEmpRef.getText(), tfPayDate.getText(),
                tfEmpName.getText(),
                tfBasicSalary.getText(),
                tfOvertime.getText(),
                tfGrossPay.getText(),
                tfTax.getText(),
                tfNIPayment.getText(),
                tfDeductions.getText(),
                tfNetPay.getText()
        );
        taPayslip.setText(receipt);
    }

    // --- 4. EXIT BUTTON LOGIC ---
    @FXML
    private void handleExit() {
        Platform.exit();
        System.exit(0);
    }

    private double parseDoubleSafe(String text) {
        try {
            return Double.parseDouble(text.trim());
        } catch (Exception e) {
            return 0.0;
        }
    }
}