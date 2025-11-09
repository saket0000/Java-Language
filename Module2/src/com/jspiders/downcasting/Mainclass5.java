package com.jspiders.downcasting;

public class Mainclass5 {
	public static void main(String[] args) {
		Flipkart.deliverProduct(new Laptop());

		Flipkart.deliverProduct(new Stove());

		Flipkart.deliverProduct(new Bed());
	}

}
