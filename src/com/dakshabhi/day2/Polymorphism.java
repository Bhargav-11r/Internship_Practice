package com.dakshabhi.day2;

class JavaCoding {
	public void code() {
		System.out.println("When in office code in the computre");
	}
}

public class Polymorphism extends JavaCoding{
	public void code() {
		System.out.println("When in home code in laptop");
	}
	public static void main() {
		JavaCoding jv = new JavaCoding();
		Polymorphism poly = new Polymorphism();
		
		jv.code();
		poly.code();
	}

}
