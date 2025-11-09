package com.jspiders.upcasting;

public class Mainclass5 {
	public static void main(String[] args) {
		Mobile mob = new Mobile();
		Flipkart.addToKart(mob); //Auto-Upcasting
		
		Television tv = new Television();
		Flipkart.addToKart(tv);  //Auto-Upcasting
		
		Refrigerator ref = new Refrigerator();
		Flipkart.addToKart(ref);  //Auto-Upcasting
	}

}
