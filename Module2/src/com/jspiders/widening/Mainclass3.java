package com.jspiders.widening;

public class Mainclass3 {

	public static void main(String[] args) {
		double p = 4.5;
		int q=(int)p;   //Narrowing: double --->int
		System.out.println(q);
		
		int x = 65;
		char y = (char)x;  //Narrowing: int --->char
		
		float a = 7.7f;
		long b = (long)a;   //Narrowing: float --->long
		System.out.println(b);
	}

}
