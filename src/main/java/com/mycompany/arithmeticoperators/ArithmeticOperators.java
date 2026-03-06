/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.arithmeticoperators;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class ArithmeticOperators {

    public static void main(String[] args) {

        JOptionPane.showMessageDialog(null, "My Message");

        int num1 = Integer.parseInt(JOptionPane.showInputDialog("Enter First Integer Value"));

        int num2 = Integer.parseInt(JOptionPane.showInputDialog("Enter Second Integer Value"));

        JOptionPane.showMessageDialog(null, "Summation: (" + num1 + "+" + num2 + " ) = " + (num1 + num2));

        JOptionPane.showMessageDialog(null, "Difference: (" + num1 + "-" + num2 + " ) = " + (num1 - num2));

        JOptionPane.showMessageDialog(null, "Product: (" + num1 + "*" + num2 + " ) = " + (num1 * num2));

        JOptionPane.showMessageDialog(null, "Quotient: (" + num1 + "/" + num2 + " ) = " + (num1 / num2));

        JOptionPane.showMessageDialog(null, "Reminder: (" + num1 + "%" + num2 + " ) = " + (num1 % num2));
    }
}
