package com.mycompany.calculator;
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        double num1, num2;
        char operator;
        double result;
        System.out.println("Welcome to Vhulenda's calculator");
        System.out.println("Enter the first number");

        // Ask the user for the first number
        System.out.print("Enter first number: ");
        num1 = input.nextDouble();

        // Ask for the operator
        System.out.print("Enter an operator (+, -, *, /): ");
        operator = input.next().charAt(0);

        // Ask for the second number
        System.out.print("Enter second number: ");
        num2 = input.nextDouble();

        // Perform calculation using switch
        switch (operator) {

            case '+':
                result = num1 + num2;
                System.out.println("Result = " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Result = " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Result = " + result);
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result = " + result);
                } else {
                    System.out.println("Error: Cannot divide by zero.");
                }
                break;

            default:
                System.out.println("Error: Invalid operator.");
        }

        // Close scanner
        input.close();
    }
}
        
     
        
        
        
        
        
  
