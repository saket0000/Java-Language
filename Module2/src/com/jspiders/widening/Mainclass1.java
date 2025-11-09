package com.jspiders.widening;

public class Mainclass1 {

	public static void main(String[] args) {
		int a = 13;
		double b = a;//widening int ------>double
		System.out.println(b);

		
		char c = 'A';
		int d = c; //widening char ------>int
		System.out.println(d);
		
		float e = 2.34f;
		double f = e; //widening float ------>double
		System.out.println(f);
	}

}
