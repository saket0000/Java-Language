package com.jspider.constructorOverloading;
class Employee 
{
	Employee(double ctc)
	{
		System.out.println("software associate");
	}
	Employee(double ctc,double bonus){
		System.out.println("Lead Associate");
	}
	Employee(double ctc,double bonus,double benefits){
		System.out.println("Manager");
	}
}
public class Mainclass4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1 = new Employee(4.5);
		Employee e2 = new Employee(6.5,3.0);
		Employee e3 = new Employee(10.0,4.5,4.5);

	}

}
