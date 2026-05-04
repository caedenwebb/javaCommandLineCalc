package com.caedenwebb;

import java.util.HashMap;
import java.util.LinkedList;
import java.math.*;
import java.lang.ArithmeticException;

public class Calculator {
	HashMap<Character, Character> opList = new HashMap<Character, Character>();
	
	public Calculator() {
		this.opList.put('+', '+');
		this.opList.put('-', '-');
		this.opList.put('*', '*');
		this.opList.put('/', '/');
		this.opList.put('(', '(');
		this.opList.put(')', ')');
		this.opList.put('^', '^');
	}
	
	public Result executeString(String userInput) {
		Result res = new Result();
		
		// Solve all operations within parentheses
		int openParentheses = 0;
		int beginIndex = 0;
		int endIndex = 0;
		
		for (int i = 0; i < userInput.length(); i++) {
			if (userInput.charAt(i) == '(') {
				if (openParentheses == 0) {
					beginIndex = i;
					openParentheses = openParentheses + 1;
				}
				else {
					openParentheses = openParentheses + 1;
					continue;
				}
			}
			else if (userInput.charAt(i) == ')') {
				if (openParentheses == 1) {
					endIndex = i;
					openParentheses = openParentheses - 1;
					String parenOp = userInput.substring(beginIndex + 1, endIndex);
					Result subOpResult = this.executeString(parenOp);
					if (subOpResult.resultValid == true) {
						String resultString = Double.toString(subOpResult.result);
						String beforeString = userInput.substring(0, beginIndex);
						String afterString = userInput.substring(endIndex + 1);
						
						userInput = beforeString + resultString + afterString;
						i = 0;
						beginIndex = 0;
						endIndex = 0;
					}
					else {
						res.resultValid = false;
						res.error = subOpResult.error;
						return res;
					}
					
				}
				else {
					openParentheses = openParentheses - 1;
					continue;
				}
			}
			else {
				continue;
			}
		}
		
		// Solve all exponential operations
		for (int i = 0; i < userInput.length(); i++) {
			if (userInput.charAt(i) == '^') {
				
			}
			else {
				continue;
			}
		}
		
		// Solve all multiplication/division operations
		for (int i = 0; i < userInput.length(); i++) {
			if (userInput.charAt(i) == '*') {
				int firstNumberBeginIndex = i - 1;
				int secondNumberBeginIndex = i + 1;
				int secondNumberEndIndex = i + 1;
				
				// Find the beginning of the first operand
				while (opList.get(userInput.charAt(firstNumberBeginIndex)) == null && firstNumberBeginIndex > 0) {
					firstNumberBeginIndex = firstNumberBeginIndex - 1;
				}
				
				// Find the end of the second operand
				while (opList.get(userInput.charAt(secondNumberEndIndex)) == null && secondNumberEndIndex < userInput.length() - 1) {
					secondNumberEndIndex = secondNumberEndIndex + 1;
				}
				
				// Extract numbers from string
				String firstNumber = userInput.substring(firstNumberBeginIndex, i);
				String secondNumber = userInput.substring(i + 1, secondNumberEndIndex + 1);
				
				// Run multiplication operation
				double firstNumDouble = Double.valueOf(firstNumber);
				double secondNumDouble = Double.valueOf(secondNumber);
				double answer = firstNumDouble * secondNumDouble;
				
				// Reconstruct string with result in place of the operation
				String answerString = Double.toString(answer);
				String beginningString = userInput.substring(0, firstNumberBeginIndex);
				String endString = userInput.substring(secondNumberEndIndex, userInput.length());
				userInput = beginningString + answerString + endString;
				i = 0;
				
			}
			else if (userInput.charAt(i) == '/') {
				int firstNumberBeginIndex = i - 1;
				int secondNumberBeginIndex = i + 1;
				int secondNumberEndIndex = i + 1;
				
				// Find the beginning of the first operand
				while (opList.get(userInput.charAt(firstNumberBeginIndex)) == null && firstNumberBeginIndex > 0) {
					firstNumberBeginIndex = firstNumberBeginIndex - 1;
				}
				
				// Find the end of the second operand
				while (opList.get(userInput.charAt(secondNumberEndIndex)) == null && secondNumberEndIndex < userInput.length() - 1) {
					secondNumberEndIndex = secondNumberEndIndex + 1;
				}
				
				// Extract numbers from string
				String firstNumber = userInput.substring(firstNumberBeginIndex, i);
				String secondNumber = userInput.substring(i + 1, secondNumberEndIndex + 1);
				
				// Run division operation
				double firstNumDouble = Double.valueOf(firstNumber);
				double secondNumDouble = Double.valueOf(secondNumber);
				double answer = 0;
				if (secondNumDouble != 0.00) {
					answer = firstNumDouble / secondNumDouble;
				}
				else {
					res.error = "Error: Divide by Zero";
					res.resultValid = false;
					return res;
				}
				
				
				// Reconstruct string with result in place of the operation
				String answerString = Double.toString(answer);
				String beginningString = userInput.substring(0, firstNumberBeginIndex);
				String endString = userInput.substring(secondNumberEndIndex, userInput.length());
				userInput = beginningString + answerString + endString;
				i = 0;
			}
			else {
				continue;
			}
		}
		
		// Solve all addition/subtraction operations
		for (int i = 0; i < userInput.length(); i++) {
			if (userInput.charAt(i) == '+') {
				int firstNumberBeginIndex = i - 1;
				int secondNumberBeginIndex = i + 1;
				int secondNumberEndIndex = i + 1;
				
				// Find the beginning of the first operand
				while (opList.get(userInput.charAt(firstNumberBeginIndex)) == null && firstNumberBeginIndex > 0) {
					firstNumberBeginIndex = firstNumberBeginIndex - 1;
				}
				
				// Find the end of the second operand
				while (opList.get(userInput.charAt(secondNumberEndIndex)) == null && secondNumberEndIndex < userInput.length() - 1) {
					secondNumberEndIndex = secondNumberEndIndex + 1;
				}
				
				// Extract numbers from string
				String firstNumber = userInput.substring(firstNumberBeginIndex, i);
				String secondNumber = userInput.substring(i + 1, secondNumberEndIndex + 1);
				
				// Run multiplication operation
				double firstNumDouble = Double.valueOf(firstNumber);
				double secondNumDouble = Double.valueOf(secondNumber);
				double answer = firstNumDouble + secondNumDouble;
				
				// Reconstruct string with result in place of the operation
				String answerString = Double.toString(answer);
				String beginningString = userInput.substring(0, firstNumberBeginIndex);
				String endString = userInput.substring(secondNumberEndIndex, userInput.length());
				userInput = beginningString + answerString + endString;
				i = 0;
			}
			else if (userInput.charAt(i) == '-') {
				int firstNumberBeginIndex = i - 1;
				int secondNumberBeginIndex = i + 1;
				int secondNumberEndIndex = i + 1;
				
				// Find the beginning of the first operand
				while (opList.get(userInput.charAt(firstNumberBeginIndex)) == null && firstNumberBeginIndex > 0) {
					firstNumberBeginIndex = firstNumberBeginIndex - 1;
				}
				
				// Find the end of the second operand
				while (opList.get(userInput.charAt(secondNumberEndIndex)) == null && secondNumberEndIndex < userInput.length() - 1) {
					secondNumberEndIndex = secondNumberEndIndex + 1;
				}
				
				// Extract numbers from string
				String firstNumber = userInput.substring(firstNumberBeginIndex, i);
				String secondNumber = userInput.substring(i + 1, secondNumberEndIndex + 1);
				
				// Run multiplication operation
				double firstNumDouble = Double.valueOf(firstNumber);
				double secondNumDouble = Double.valueOf(secondNumber);
				double answer = firstNumDouble - secondNumDouble;
				
				// Reconstruct string with result in place of the operation
				String answerString = Double.toString(answer);
				String beginningString = userInput.substring(0, firstNumberBeginIndex);
				String endString = userInput.substring(secondNumberEndIndex, userInput.length());
				userInput = beginningString + answerString + endString;
				i = 0;
			}
			else {
				continue;
			}
		}
		
		res.resultValid = true;
		res.result = Double.valueOf(userInput);
		
		return res;
	}

}
