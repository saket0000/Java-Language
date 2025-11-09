package com.jspiders.constructorchaining;
class Delta{
	Delta(){
		this(7);
		System.out.println("Delta() constructor");
	}
	Delta(int arg){
		System.out.println("Delta(int) constructor");
	}
}
class Example extends Delta{
	Example(){
		this(10);
		System.out.println("Example() constructor");
	}
	Example(int arg){
		System.out.println("Example(int) constructor");
	}
}
public class Mainclass7 {
	public static void main(String[] args) {
		Example ex = new Example();
	}

}
