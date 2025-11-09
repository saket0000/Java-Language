package com.jspiders.overriding;
class FacebookOld{
	void reaction() {
		System.out.println("Like");
	}
}
class FacebookNew extends FacebookOld{
	@Override
	void reaction() {
		System.out.println("Like,Wow,Love,Angry,HaHa");
	}
}
public class Mainclass3 {
	public static void main(String[] args) {
		FacebookOld fbOld = new FacebookOld();
		fbOld.reaction();
		
		FacebookNew fbNew = new FacebookNew();
		fbNew.reaction();
		
		FacebookOld ref = new FacebookNew();
		ref.reaction();
	}

}
