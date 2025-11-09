package com.jspiders.upcasting;
class Delta{
	int val = 100;
}
class Example extends Delta{
	int num = 200;
}
public class Mainclass3 {
	public static void main(String[] args) {
		Delta ref = new Example();  //UPCASTING: Example-->Delta
		System.out.println(ref.val);
	}

}
