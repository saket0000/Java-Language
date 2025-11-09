
class Example
{
	static char ch = 's';
	static boolean bool = true;
	
	static void disp()
	{
		System.out.println("Executing disp()....");
	}
	
	static void send()
	{
		System.out.println("Executing send()....");
	}
}
public class Mainclass3
{
	
	public static void main(String[] args)
	{
		System.out.println(Example.ch);
		System.out.println(Example.bool);
		Example.disp();
		Example.send();
	}
}