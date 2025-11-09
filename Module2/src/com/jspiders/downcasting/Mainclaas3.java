package com.jspiders.downcasting;
class Delta{
	int val = 100;
}
class Example extends Delta {
	int num = 200;
}
public class Mainclaas3 {
	public static void main(String[] args) {
		Delta ref = new Example();
		System.out.println(ref.val);
		Example ex = (Example)ref;  //DOWNCASTING : Delta ----> Example
		System.out.println(ex.val);
		System.out.println(ex.num);
	}

}
