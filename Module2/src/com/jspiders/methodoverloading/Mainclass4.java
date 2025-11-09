package com.jspiders.methodoverloading;
class Flipkart{
	void payment() {
		System.out.println("COD");
	}
	void payment(String upi) {
		System.out.println("UPI");
	}
	void payment(long card) {
		System.out.println("CARD");
	}
	void payment(String un,String pwd) {
		System.out.println("NETBANKING");
	}
}
public class Mainclass4 {
	public static void main(String[] args) {
		Flipkart ref = new Flipkart();
		ref.payment();
		ref.payment("GPAY");
		ref.payment(12345678912345L);
	}

}
