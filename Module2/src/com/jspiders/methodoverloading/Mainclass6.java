package com.jspiders.methodoverloading;
class Irctc{
	void search(int trainNumber) {
		System.out.println("Search with train number");
	}
	void search(String src, String dest) {
		System.out.println("Search with Location");
	}
	void search(long pnr) {
		System.out.println("Search with PNR");
	}
}
public class Mainclass6 {
	public static void main(String[] args) {
		Irctc obj = new Irctc();
		obj.search(120224);
		obj.search("BLR","DEL");
		obj.search(123454345555455L);
	}

}
