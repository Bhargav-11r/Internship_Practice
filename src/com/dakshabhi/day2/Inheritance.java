package com.dakshabhi.day2;

class java {
	String name = "Bhargav";
	java(){
		System.out.println("this is constructor");
	}
	public void sound() {
		System.out.println("Coding in JAVA");
		
	}
}

public class Inheritance extends java {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		Inheritance inh = new Inheritance();
		inh.sound();

	}

}
