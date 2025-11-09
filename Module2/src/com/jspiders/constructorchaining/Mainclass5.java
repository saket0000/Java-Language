package com.jspiders.constructorchaining;
class Demo {
	Demo(){
		System.out.println("Demo() constructor chaining");
	}
}

class Sample extends Demo{
	Sample(){
		super();
		System.out.println("Sample() constructor");
	}
}
public class Mainclass5 {
	public static void main(String[] args) {
		Sample ref = new Sample();
	}

}
