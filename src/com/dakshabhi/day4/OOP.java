package com.dakshabhi.day4;

interface Company{
	public void idCard();
}

class Employee implements Company {
	public void idCard() {
		System.out.println("Every employee must carry in Id Card");
	}
	public void work() {
		System.out.println("Wmploye works in -- Compnay");
	}

}

class Developer extends Employee {
	@Override
	public void work() {
		System.out.println("Developer works in the developer team");
	}
	
}

class Manager extends Employee{
	@Override
	public void work() {
		System.out.println("Maanager manages the teams");
	}
	public void work(int hours) {
		System.out.println("Employee works :"+ hours +" hours");
	}
}

public class OOP{
	public static void main(String[] args) {
		Employee e = new Employee();
		e.idCard();
		e.work();
		Developer d = new Developer();
		d.work();
		d.idCard();
		Manager m = new Manager();
		m.work();
		m.work(9);
		m.idCard();
	}
}