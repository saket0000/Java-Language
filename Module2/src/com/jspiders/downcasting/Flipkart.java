package com.jspiders.downcasting;

public class Flipkart {
	static void deliverProduct(Product p) {
		if (p instanceof Laptop) {
			System.out.println("Deliver in scooter/bike");
		}
		else if(p instanceof Stove){
			System.out.println("Deliver in mini truck");
		}
		else if(p instanceof Bed) {
			System.out.println("Deliver in truck");
		}
	}

}
