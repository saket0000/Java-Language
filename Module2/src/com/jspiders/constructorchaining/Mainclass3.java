package com.jspiders.constructorchaining;
class Amazon
{
	Amazon(){
		System.out.println("Initialize shopping");
	}
	Amazon(double subscription){
		this();
		System.out.println("Initialize Prime video");
		System.out.println("Initialize Amazon Music");
	}
}
public class Mainclass3 {
	public static void main(String[] args) {
		Amazon regular = new Amazon();
		System.out.println("--------------");
		Amazon prime = new Amazon(1499.0);
	}

}
