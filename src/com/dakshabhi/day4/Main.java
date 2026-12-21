	package com.dakshabhi.day4;
	
	public class Main {
	
		public static void main(String[] args) {
	
			int[][] marks = { { 10, 20, 20, 20, 20 }, { 20, 10, 20, 10, 20 }, { 10, 10, 20, 10, 20 } };
	
			Student s1 = new Student(1, "Kartik", marks[0]);
			Student s2 = new Student(2, "Arjun", marks[1]);
			Student s3 = new Student(3, "Pratik", marks[2]);
			int topper = 0;
			Student[] students = { s1, s2, s3 };
			for (int i = 0; i < students.length; i++) {
				System.out.println("Student Name :- " + students[i].name);
				System.out.println("Total marks : " + students[i].calculateTotal());
				System.out.println("Average :" + students[i].calculateAverage());
	
			}
	
			for (int i = 1;i<students.length;i++) {
				
				if(students[i].calculateTotal() > students[topper].calculateTotal()) {
					topper = i;
					
				}
				
				
			}
			System.out.println("Topper Name :"+students[topper].name);
			System.out.println("Topper is :" + students[topper].calculateTotal());
	
		}
	}