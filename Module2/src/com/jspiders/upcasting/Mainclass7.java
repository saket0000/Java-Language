package com.jspiders.upcasting;

public class Mainclass7 {
	public static void main(String[] args) {
		Red r = new Red();
		ColorPalette.addColor(r);
		
		Blue b = new Blue();
		ColorPalette.addColor(b);
		
		Green g = new Green();
		ColorPalette.addColor(g);
	}
}
