package com.jspider.constructorOverloading;
class City
{
	City(int a){
		System.out.println("New york");
	}
	City(int a,int b){
		System.out.println("London");
	}
	City(int a,int b,int c){
		System.out.println("Paris");
	}
}
public class Mainclass1 {

	public static void main(String[] args) {
		City c1 = new City(12,14,17);
		City c2 = new City(15,12);
		City c3 = new City(18);

	}

}
