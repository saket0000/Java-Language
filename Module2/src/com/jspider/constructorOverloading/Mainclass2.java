package com.jspider.constructorOverloading;
class SoftwareEngineer
{
	SoftwareEngineer(int a, String s) {
		System.out.println("Developer");
	}
	SoftwareEngineer(String s, int a) {
		System.out.println("Tester");
}
public class Mainclass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SoftwareEngineer sde = new SoftwareEngineer(10,"Jspiders");
		SoftwareEngineer sdet = new SoftwareEngineer("Qspiders",10);

	}

}
