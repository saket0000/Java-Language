package com.jspiders.methodoverloading;
class Sample{
	void play(int a) {
		System.out.println("PUBG");
	}
	void play(int a,int b) {
		System.out.println("COD");
	}
	void play(int a,int b,int c) {
		System.out.println("FreeFire");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Sample ref = new Sample();
		ref.play(12,10,15);
		ref.play(14);
		ref.play(13,17);
	}

}
