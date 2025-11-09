package com.jspiders.inheritance;

class Demo
{
	int val = 100;
	void test()
	{
		System.out.println("Executing test()......");
	}
}
class Sample extends Demo
{
	
}
public class Mainclass1 {

	public static void main(String[] args) {
		Sample obj = new Sample();
		System.out.println(obj.val);
		obj.test();

	}

}
