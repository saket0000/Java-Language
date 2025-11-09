package com.jspiders.overriding;
class Windows10{
	void startMenu() {
		System.out.println("List-View");
	}
}
class Windows11 extends Windows10{
	@Override
	void startMenu(){
		System.out.println("Box-View");
	}
}
public class Mainclass5 {
	public static void main(String[] args) {
		Windows10 ref = new Windows11();
		ref.startMenu();
	}

}
