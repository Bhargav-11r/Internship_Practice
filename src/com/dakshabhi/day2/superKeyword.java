package com.dakshabhi.day2;
class Animal {
	void makeSound() {
		System.out.println("Animal make sound:");
	}
}
class Dog extends Animal{
	void makeSound() {
		super.makeSound();
		System.out.println("Dog barks like bow bow");
	}
}
public class superKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog dog = new Dog();
		dog.makeSound();

	}

}
