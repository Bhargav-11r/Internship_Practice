package com.dakshabhi.day2;

abstract class College {
	public abstract void name();
	public void studentName() {
		System.out.println("Your name is currently default:::---");
	}
}
public class Abstraction extends College{
	
	@Override
	public void name() {
		System.out.println("Something");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		    Abstraction abs = new Abstraction();
		    abs.name();

	}

}
