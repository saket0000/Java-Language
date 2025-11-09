package com.jspiders.overriding;
class Whatsapp1{
	void deliveryReport() {
		System.out.println("Sent");
	}
}
class Whatsapp2 extends Whatsapp1{
	void deliveryReport() {
		System.out.println("Sent-Delivered");
	}
}
class Whatsapp3 extends Whatsapp2{
	void deliveryReport() {
		System.out.println("Sent-Delivered-Seen");
	}
}
public class Mainclass4 {
	public static void main(String[] args) {
		Whatsapp1 ref = new Whatsapp3();
		ref.deliveryReport();
	}

}
