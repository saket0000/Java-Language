package com.jspiders.constructorchaining;
class Helper
{
	Helper(){
		System.out.println("Helper() Constructor");
	}
	Helper(int a){
		this();
		System.out.println("Helper(int) Constructor");
	}
}
public class Mainclass1 {

	public static void main(String[] args) {
		Helper h = new Helper(10);

	}

}
