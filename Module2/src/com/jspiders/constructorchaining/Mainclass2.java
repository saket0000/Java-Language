package com.jspiders.constructorchaining;
class Utility
{
	Utility(int arg){
		System.out.println("Utility(int) Constructor");
	}
	Utility(double arg){
		this(10);
		System.out.println("Utility(double) Constructor");
	}
	Utility(String arg){
		this(4.5);
		System.out.println("Utility(Strimh) Constructor");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Utility u1 = new Utility("Saket");
	}

}
