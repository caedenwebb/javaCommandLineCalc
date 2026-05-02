package com.caedenwebb;

import java.util.HashMap;


public class Parser {

	String userInput;
	HashMap<Character, Character> validCharMap = new HashMap<Character, Character>();
	
	
	public Parser() {
		this.validCharMap.put('+', '+');
		this.validCharMap.put('-', '-');
		this.validCharMap.put('*', '*');
		this.validCharMap.put('/', '/');
		this.validCharMap.put('(', '(');
		this.validCharMap.put(')', ')');
		this.validCharMap.put('.', '.');
		this.validCharMap.put('^', '^');
		this.validCharMap.put('0', '0');
		this.validCharMap.put('1', '1');
		this.validCharMap.put('2', '2');
		this.validCharMap.put('3', '3');
		this.validCharMap.put('4', '4');
		this.validCharMap.put('5', '5');
		this.validCharMap.put('6', '6');
		this.validCharMap.put('7', '7');
		this.validCharMap.put('8', '8');
		this.validCharMap.put('9', '9');
	}
	
	public void setUserInput(String userInput) {
		this.userInput = userInput.replaceAll(" ", "");
	}
	
	public boolean validateStringFormat() {
		// Scan string for improper formatting of string (i.e. a ')' before a '(' character, or a '(' character without a corresponding ')' character)
		int openParentheses = 0;
		boolean closedFirstError = false;
		for (int i = 0; i < this.userInput.length(); i++) {
			if (openParentheses == 0 && this.userInput.charAt(i) == ')') {
				closedFirstError = true;
				break;
			}
			else if (this.userInput.charAt(i) == '(') {
				openParentheses = openParentheses + 1;
			}
			else if (this.userInput.charAt(i) == ')') {
				openParentheses = openParentheses - 1;
			}
			else {
				continue;
			}
		}
		
		if (closedFirstError == true) {
			System.out.println("Error: ')' without a matching '(' character.");
			return false;
		}
		
		if (openParentheses != 0) {
			System.out.println("Error: '(' without a matching ')' character");
			return false;
		}
		
		return true;

	}
	
	
	public boolean validateStringCharacters() {
		// Scan string for invalid characters
		boolean invalidCharacterDetected = false;
		for (int i = 0; i < this.userInput.length(); i++) {
			if (this.validCharMap.get(this.userInput.charAt(i)) != null) {
				continue;
			}
			else {
				System.out.println("Error: Invalid character detected: '" + this.userInput.charAt(i) + "'");
				invalidCharacterDetected = true;
				break;
			}
		}

		if (invalidCharacterDetected == true) {
			return false;
		}
		else {
			return true;
		}
	
	}
	
	public String normalizeUserInput() {
		String normalizedUserInput = this.userInput.replaceAll(" ", "");
		return normalizedUserInput;
	}
	
	public void extractOperations() {
		
	}
	
	public void extractNumbers() {
		
	}
	
	
	
}
	

