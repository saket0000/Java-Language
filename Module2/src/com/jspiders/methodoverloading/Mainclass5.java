package com.jspiders.methodoverloading;
class Facebook{
	void login(String un, String pwd) {
		System.out.println("Login with usernamer and password");
	}
	void login(long mn, String pwd) {
		System.out.println("Login with mobile number and password");
	}
}
public class Mainclass5 {
	public static void main(String[] args) {
		Facebook fb = new Facebook();
		fb.login("java","java123");
		fb.login(467578595895L,"jsp123");
	}

}
