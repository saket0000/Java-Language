package com.jspider.constructorOverloading;
class Nexon
{
	Nexon(int a){
		System.out.println("Petrol variant");
	}
	Nexon(double d){
		System.out.println("Diesel variant");
	}
	Nexon(String s){
		System.out.println("Electric variant");
	}
}
public class Mainclass5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Nexon nex1 = new Nexon(10);
		Nexon nex2 = new Nexon(4.5);
		Nexon nex3 = new Nexon("ABC");

	}

}
