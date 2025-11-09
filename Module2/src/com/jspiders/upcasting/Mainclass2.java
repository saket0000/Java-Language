 package com.jspiders.upcasting;
class Alpha{
	void test() {
		System.out.println("executing test()....");
	}
}
class Beta extends Alpha{
	void disp() {
		System.out.println("executing disp()....");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Beta ref =new Beta();
		ref.test();
		ref.disp();
		Alpha obj = ref;   //UPCASTING: Beta ------> Alpha
		obj.test();
	}

}
