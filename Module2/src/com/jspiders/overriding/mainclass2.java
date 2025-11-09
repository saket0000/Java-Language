package com.jspiders.overriding;
class Father {
	void motorCycle() {
		System.out.println("Normal");
	}
}
class Son extends Father{
	@Override
	void motorCycle() {
		System.out.println("Abnormal");
	}
}
public class mainclass2 {
	public static void main(String[] args) {
		Father obj = new Son();
		obj.motorCycle();
	}

}
