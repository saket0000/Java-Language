class Utility
{
	char ch;
	
	{
		System.out.println("Executing non-static Blocks");
		ch = 'A';
	}
	
	public static void main(String[] args)
	{
		
		System.out.println("Program starts");
		Utility obj = new Utility();
		System.out.println(obj.ch);
		System.out.println("Program Ends");
	}
}