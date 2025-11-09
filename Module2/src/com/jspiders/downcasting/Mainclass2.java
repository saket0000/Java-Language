package com.jspiders.downcasting;
class Alpha {
	void play() {
		System.out.println("Executing play()...");
	}
}
class Beta extends Alpha {
	void help() {
		System.out.println("Executing help()....");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Alpha ref = new Beta();
		ref.play();
		Beta obj = (Beta)ref;   //Downcasting : Alpha ------> Beta
		obj.play();
		obj.help();
	}

}
