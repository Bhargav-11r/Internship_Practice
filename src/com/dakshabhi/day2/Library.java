package com.dakshabhi.day2;

class Encapsulation {
	private String bookName;
	private int bookNumber;
	
	public void setName(String bookName) {
		this.bookName = bookName;
	}
	
	public void setNumber(int bookNumber) {
		this.bookNumber = bookNumber;
	}
	
	public String getName() {
		return bookName;
	}
	
	public int getNumber() {
		return bookNumber;
	}
}
public class Library {
	public static void main() {
		Encapsulation encap = new Encapsulation();
		encap.setName("Akash");
		System.out.println(encap.getName());
		encap.setNumber(2);
		System.out.println(encap.getNumber());
		//System.out.println(encap.bookName);
	}
}
