package com.caedenwebb;

import java.util.Scanner;

public class Main {
	public static void main(String args[]) {
		System.out.println("Command Line Calculator v. 1.0");
		
		Scanner userInputScanner = new Scanner(System.in);
		Parser parser = new Parser();
		Calculator calc = new Calculator();
		
		while (true) {
			// Get user input from the user
			System.out.print(">> ");
			String userInput = userInputScanner.nextLine();
			
			// Exit calculator if user enters 'q' or 'quit'
			if (userInput.equals("q") || userInput.equals("quit")) {
				break;
			}
			
			// Set parser context
			parser.setUserInput(userInput);
			
			// Scan string for improper formatting of parentheses
			boolean validationResult = parser.validateStringFormat();
			if (validationResult == false) {
				continue;
			}
			
			// Scan string for invalid characters
			validationResult = parser.validateStringCharacters();
			if (validationResult == false) {
				continue;
			}
			
			// Execute operation
			Result res = calc.executeString(userInput);
			if (res.resultValid == true) {
				System.out.println("Result: " + res.result);
			}
			else {
				System.out.println(res.error);
			}
		}
		
		userInputScanner.close();
	
	
	}
}