package com.dakshabhi.day2;

class outerClass {
	
	int x = 10;
	
	class innerClass {
		void innerMethod() {
			System.out.println("Value of x is:" + x );
		}
	}
}

	

public class Main {
	
    public static void main(String[] args) {
    	
    	outerClass outer = new outerClass();
    	outerClass.innerClass inner = outer.new innerClass();
    	inner.innerMethod();
  
    }

}
