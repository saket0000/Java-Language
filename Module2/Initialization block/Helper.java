class Helper
{
	double val;
	
	{
		val = 2.3;
	}
	
	{
		val = 4.5;
	}
	{
		val = 8.2;
	}
	
	public static void main(String[] args)
	{
		
		System.out.println("Program starts");
		Helper ref = new Helper();
		System.out.println(ref.val);
		System.out.println("Program Ends");
	}
}