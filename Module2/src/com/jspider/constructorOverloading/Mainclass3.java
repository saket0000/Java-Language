package com.jspider.constructorOverloading;
class Amazon
{
	Amazon()
	{
		System.out.println("Initialize shoping");
	}
	Amazon(double fees)
	{
		System.out.println("Initialize shoping");
		System.out.println("Initialize prime video");
		System.out.println("Initialize Amazon Musin");
	}
}
public class Mainclass3 {
	public static void main(String[] args)
	{
		
	
		// TODO Auto-generated method stub
	Amazon a1 = new Amazon();
	Amazon a2 = new Amazon();
	
	}

}
