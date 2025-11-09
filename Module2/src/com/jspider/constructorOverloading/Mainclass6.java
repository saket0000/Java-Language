package com.jspider.constructorOverloading;
class Student
{
	Student()
	{
		System.out.println("Personam Details");
		System.out.println("Academic Details");
	}
	Student(boolean exp)
	{
		System.out.println("Personam Details");
		System.out.println("Academic Details");
		System.out.println("Experiance Details");
	}
}
public class Mainclass6 {

	public static void main(String[] args) {
		Student s1 = new Student();
		System.out.println("----------------------");
		Student s2 = new Student(true);

	}

}
