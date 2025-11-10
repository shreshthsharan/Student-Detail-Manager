package com.labs;
import java.util.Scanner;
/*Problem: Student Details Manager
Problem Description
You are tasked with creating a simple Student Details Manager.
Create a Student class with two private fields:
name (String)
rollNo (int)
Implement setter methods to assign values to name and rollNo.
Implement getter methods to retrieve and display these values.

Write a program to create a Student object, set the details, and display them.
Requirements:
The name and rollNo fields must be private.
Use setters to assign values.
Use displayDetails() to display the student's details.

Input
Enter Student Name: John Doe
Enter Roll Number: 101

Expected Output
Student Details:
Name: John Doe
Roll Number: 101*/


class Student{
	private String name;
	private int rollNo;
	String std;
	public void setStd(String std) {
		this.std=std;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setRoll(int rollNo) {
		this.rollNo=rollNo;
	}
	public String getStd() {
		return this.std;
	}
	public String getName() {
		return this.name;
	}
	public int getRollNo() {
		return this.rollNo;
	}
	public void displayDetails() {
		System.out.println("Student Details: ");
		System.out.println("Standard: "+getStd());
		System.out.println("Name: "+getName());
		System.out.println("Roll No: "+getRollNo());
	}
}

public class StudentDetailManager {

	public static void main(String[] args) {
		Student s1 = new Student();
		s1.setStd("8th");
		s1.setName("Shubham");
		s1.setRoll(25);
		s1.displayDetails();
		
		
		

	}

}
