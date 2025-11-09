class Beta
{
	char p = 's';
	boolean q = true;
	void disp()
	{
		System.out.println("Execution disp()....");
	}
	
	void push()
	{
		System.out.println("Execution push()....");
	}
	
}

class Mainclass6
{
	public static void main(String [] args)
	{
		Beta ref = new Beta();
		
		System.out.println(ref.p);
		System.out.println(ref.q);
		ref.disp();
		ref.push();
	}
}