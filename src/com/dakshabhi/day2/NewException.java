package com.dakshabhi.day2;
class InvalidAgeException extends Exception{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidAgeException(String message) {
		super(message);
	}
}

public class NewException {

	static void checkAge(int age) throws InvalidAgeException {
		if(age<18) {
			throw new InvalidAgeException("You are not eligible");
		}
		else {
			System.out.println("You are eligible");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			checkAge(15);
		} 
		catch(InvalidAgeException e) {
			System.out.println("Exception:"+e.getMessage());
		}
	}

}
