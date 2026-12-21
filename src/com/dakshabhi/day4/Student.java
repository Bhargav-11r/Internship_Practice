package com.dakshabhi.day4;

public class Student {
	int id;
	String name;
	int[] marks;
	int total;
	public Student(int id,String name,int[] marks) {
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	public int calculateTotal() {
		total = 0;
		for(int i = 0;i<marks.length;i++){
			total += marks[i];
		}
		return total;
	}
	public double calculateAverage() {
		double average = 0;
		for(int totals:marks) {
			average = calculateTotal()/marks.length;
		}
		return average;
	}

}
