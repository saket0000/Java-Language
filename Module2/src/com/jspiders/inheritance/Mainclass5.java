package com.jspiders.inheritance;
class AdobeFree
{
	void read()
	{
		System.out.println("Read in Abode");
	}
}
class AdobePaid extends AdobeFree{
	void edit() {
	System.out.println("Edit in Adobe");
}
public class Mainclass5 {

	public static void main(String[] args) {
		AdobeFree free = new AdobeFree();
		free.read();
		System.out.println("---------------");
		AdobePaid paid = new AdobePaid();
		paid.read();
		paid.edit();
	}

}

