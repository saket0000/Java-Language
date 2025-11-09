class Sample
{
	int num;
	Sample()
	{
	    System.out.println("Constructor of sample");
		num = 10;
	}
}

public class Mainclass3
{
	public static void main(String[] args)
	{
		Sample ref = new Sample();
		System.out.println(ref.num);
	}
}