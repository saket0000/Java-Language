package com.jspiders.inheritance;
class watch
{
	void showDateTime() {
		System.out.println("Showing date time");
	}
}
class SmartWatch extends watch{
	void showNotification() {
		System.out.println("showing Notification");
	}
}
public class Mainclass6 {

	public static void main(String[] args) {
		SmartWatch sw = new SmartWatch();
		sw.showDateTime();
		sw.showNotification();

	}

}
