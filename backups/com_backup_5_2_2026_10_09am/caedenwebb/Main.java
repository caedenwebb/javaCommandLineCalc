package com.caedenwebb;

import java.util.Scanner;
import java.util.LinkedList;
import java.math.*;

public class Main {
	public static void main(String args[]) {
		System.out.println("Command Line Calculator v. 1.0");
		
		Scanner userInputScanner = new Scanner(System.in);
		
		while (true) {
			// Get user input from the user
			System.out.print(">> ");
			String userInput = userInputScanner.nextLine();
			
			// Exit calculator if user enters 'q' or 'quit'
			if (userInput.equals("q") || userInput.equals("quit")) {
				break;
			}
			
			// Scan string for invalid characters
			boolean invalidCharacterDetected = false;
			for (int i = 0; i < userInput.length(); i++) {
				if (userInput.charAt(i) == '+' || 
					userInput.charAt(i) == '-' || 
					userInput.charAt(i) == '*' || 
					userInput.charAt(i) == '/' || 
					userInput.charAt(i) == '(' || 
					userInput.charAt(i) == ')' ||
					userInput.charAt(i) == '.' ||
					userInput.charAt(i) == ' ' ||
					userInput.charAt(i) == '^') {
					continue;
				}
				else if (userInput.charAt(i) == '1' ||
						 userInput.charAt(i) == '2' ||
						 userInput.charAt(i) == '3' ||
						 userInput.charAt(i) == '4' || 
						 userInput.charAt(i) == '5' ||
						 userInput.charAt(i) == '6' ||
						 userInput.charAt(i) == '7' ||
						 userInput.charAt(i) == '8' ||
						 userInput.charAt(i) == '9' ||
						 userInput.charAt(i) == '0') {
					continue;
					
				}
				else {
					System.out.println("Error: Invalid character detected: '" + userInput.charAt(i) + "'");
					invalidCharacterDetected = true;
					break;
				}
			}

			if (invalidCharacterDetected == true) {
				continue;
			}
			
			
			// Scan string for improper formatting of string (i.e. a ')' before a '(' character, or a '(' character without a corresponding ')' character)
			int openParentheses = 0;
			boolean closedFirstError = false;
			for (int i = 0; i < userInput.length(); i++) {
				if (openParentheses == 0 && userInput.charAt(i) == ')') {
					closedFirstError = true;
					break;
				}
				else if (userInput.charAt(i) == '(') {
					openParentheses = openParentheses + 1;
				}
				else if (userInput.charAt(i) == ')') {
					openParentheses = openParentheses - 1;
				}
				else {
					continue;
				}
			}
			
			if (closedFirstError == true) {
				System.out.println("Error: ')' without a matching '(' character.");
				continue;
			}
			
			if (openParentheses != 0) {
				System.out.println("Error: '(' without a matching ')' character");
				continue;
			}
			
			// Execute calculation
			Result result = execute(userInput);
			
			// Print result
			if (result.resultValid == true) {
				System.out.println("Result: " + result.result);
			}
			else {
				System.out.println(result.error);
			}
			
		}
	
	
	}
	
	public static Result execute(String userInput) {
		/*
		 * Parses a string input by the user and returns a linked list of Operation objects
		 * 
		 */
		
		// Create list of operations to return to the main function
		Result result = new Result();
		
		// Normalize the string by removing spaces
		String normalizedUserInput = userInput.replaceAll(" ", "");
		
		// Execute
		result = executeHelper(userInput);
		
		// Return the list of operations to the main function
		return result;
	
	}
	
	public static Result executeHelper(String substring) {
		double answer = 0.00;
		int ops = 0;
		Result result = new Result();
		/*
		 * Opcode:
		 * 0 -- addition
		 * 1 -- subtraction
		 * 2 -- multiplication
		 * 3 -- division
		 * 4 -- exponentiation
		 * 
		 */
		
		
		// Count the number of operations
		for (int i = 0; i < substring.length(); i++) {
			if (substring.charAt(i) == '+' || 
				substring.charAt(i) == '-' || 
				substring.charAt(i) == '*' || 
				substring.charAt(i) == '/' || 
				substring.charAt(i) == '(' || 
				substring.charAt(i) == ')' ||
				substring.charAt(i) == '^') 
			{
				ops = ops + 1;
			}
			
		}
		
		// Base case: Number of operations is one, parentheses absent
		if (ops == 1) {			
			double firstOperand = 0.00;
			double secondOperand = 0.00;
			String firstOperandStr = new String();
			int curOperand = 0;
			int opcode = 0;
			String secondOperandStr = new String();
			
			// Extract operands and opcode
			for (int i = 0; i < substring.length(); i++) {
				if (substring.charAt(i) == '+' || 
					substring.charAt(i) == '-' || 
					substring.charAt(i) == '*' || 
					substring.charAt(i) == '/' || 
					substring.charAt(i) == '(' || 
					substring.charAt(i) == ')' ||
					substring.charAt(i) == '^')
				{
					curOperand = 1;
					if (substring.charAt(i) == '+') {
						opcode = 0;
					}
					else if (substring.charAt(i) == '-') {
						opcode = 1;
					}
					else if (substring.charAt(i) == '*') {
						opcode = 2;
					}
					else if (substring.charAt(i) == '/') {
						opcode = 3;
					}
					else if (substring.charAt(i) == '^') {
						opcode = 4;
					}
					continue;
				}
				
				if (curOperand == 0) {
					firstOperandStr = firstOperandStr + substring.charAt(i);
					continue;
				}
				
				if (curOperand == 1) {
					secondOperandStr = secondOperandStr + substring.charAt(i);
					continue;
				}
				
			}
			
			// Convert operands to doubles
			firstOperand = Double.parseDouble(firstOperandStr);
			secondOperand = Double.parseDouble(secondOperandStr);
			
			
			// Execute operation
			if (opcode == 0) {
				result.result = firstOperand + secondOperand;
				result.resultValid = true;
			}
			else if (opcode == 1) {
				result.result = firstOperand - secondOperand;
				result.resultValid = true;
			}
			else if (opcode == 2) {
				result.result = firstOperand * secondOperand;
				result.resultValid = true;
			}
			else if (opcode == 3) {
				result.result = firstOperand / secondOperand;
				result.resultValid = true;
				if (secondOperand == 0) {
					result.resultValid = false;
					result.error = "Undefined";
				}
			}
			else if (opcode == 4) {
				result.result = Math.pow(firstOperand, secondOperand);
				result.resultValid = true;
			}
			
		}

		// Recursive case: Number of operations is greater than one, no parentheses
		else {
			// If the number of operations equals 3
			if (ops == 3) {
				
			}
			// If the number of operations is greater than three
			else if (ops > 3) {
				// If the number of operations is even
				if (ops % 2 == 0) {
					
				}
				// If the number of operations is odd
				else {
					
				}
			}
		}
		
		// Recursive case: Number of operations is greater than one, parentheses present
		
		

		// Recursive case: Number of operations is zero or one, parentheses present
		
		
		
		// Return the result
		return result;
	}
	
	
	
}