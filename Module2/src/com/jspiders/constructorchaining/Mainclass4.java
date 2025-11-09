package com.jspiders.constructorchaining;
class Student{
	Student(){
		System.out.println("personal Details");
		System.out.println("Academic Details");
	}
	Student(boolean exp){
		this();
		System.out.println("Experiance details");
	}
}
public class Mainclass4 {
	public static void main(String[] args) {
		Student fresher = new Student();
		System.out.println("-----------");
		Student experiance = new Student(true);
	}

}
