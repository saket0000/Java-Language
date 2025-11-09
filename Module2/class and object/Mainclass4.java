class Bike
{
	int cc;
	double millage;
	void drive()
	{
		System.out.println("Driving Bike its CC "+cc);
	}
	void travel()
	{
		System.out.println("Travel in Bike with mileage  "+millage);
	}
}

public class Mainclass4
{
	public static void main(String[] args)
	{
		Bike b1 = new Bike();
		b1.cc = 150;
		b1.millage = 45.0;
		b1.drive ();
		b1.travel();
		
		Bike b2 = new Bike();
		b2.cc = 350;
		b2.millage = 25.0;
		b2.drive ();
		b2.travel();
	}
}