package com.jspiders.methodoverloading;
class Demo{
	void test(int a) {
		System.out.println("White Box Testing");
	}
	void test(double d) {
		System.out.println("Black Box Testing");
	}
	void test(String s) {
		System.out.println("Gray Box Testing");
	}
}
public class Mainclass1 {
	public static void main(String[] args) {
		Demo ref = new Demo();
		ref.test(10);
		ref.test(4.5);
		ref.test("Java");
	}
}
