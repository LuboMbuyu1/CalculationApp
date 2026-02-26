/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculationapp;

import javax.swing.JOptionPane;
/**
 *
 * @author lab_services_student
 */
public class CalculationApp {

    public static void main(String[] args) {
        int valOne = Integer.parseInt(JOptionPane.showInputDialog(null, "Please enter number", "Value One",JOptionPane.QUESTION_MESSAGE));
        
        int valTwo = Integer.parseInt(JOptionPane.showInputDialog(null, "Please enter number", "Value Two",JOptionPane.QUESTION_MESSAGE));
        
        int addResult = valOne + valTwo;
        int subResult = valOne - valTwo;
        int mulResult = valOne * valTwo;
        int divResult = valOne / valTwo;
        
        JOptionPane.showMessageDialog(null,
    "Add: " + addResult +
    " Sub: " + subResult +
    " Mul: " + mulResult +
    " Div: " + divResult,
    "Results",
    JOptionPane.INFORMATION_MESSAGE);
    }
}
