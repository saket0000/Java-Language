package com.jspiders.upcasting;
class Demo{
	
}
class Sample extends Demo{
	
}
public class Mainclass1 {
	public static void main(String[] args) {
		Sample ref = new Sample();
		Demo obj = ref;  //UPCASTING: sample----->Demo
		System.out.println(ref);
		System.out.println(obj);
	}

}
