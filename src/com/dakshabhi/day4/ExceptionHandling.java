package com.dakshabhi.day4;

class InvalidAmountException extends Exception{
	public InvalidAmountException(String message) {
		super(message);
	}
	}

public class ExceptionHandling {
	public void checkAmount(int amount) throws InvalidAmountException{
		if(amount<0) {
			throw new InvalidAmountException("Ampunt cannot be negative");
		}
		else {
			System.out.println("Amount will b shown...");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExceptionHandling exp = new ExceptionHandling();
		try {
			exp.checkAmount(-1);
		}
		catch(InvalidAmountException e) {
			System.out.println("Error :"+e.getMessage());
		}
		finally {
			System.out.println("This is final;y block");
		}

	}

}
