package com.jspiders.inheritance;
class Alpha 
{
	void help()
	{
		System.out.println("Executing help()....");
	}
}
class Beta extends Alpha
{
	void play()
	{
		System.out.println("Executing play()....");
	}
}
public class Mainclass2 {

	public static void main(String[] args) {
		Alpha ref = new Alpha(); //Super-class
		ref.help();
//		ref.play(); not possible
		Beta obj = new Beta(); //sub-class
		obj.help();
		obj.play();

	}

}
