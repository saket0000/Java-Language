package com.jspiders.methodoverloading;
class Person{
	void eat(int a,String s) {
		System.out.println("Vegetarian");
	}
	void eat(String s,int a) {
		System.out.println("Non-Vegetarian");
	}
}
public class Mainclass3 {
	public static void main(String[] args) {
		Person obj = new Person();
		obj.eat(10, "ABCD");
		obj.eat("ABCD",10);
	}

}
