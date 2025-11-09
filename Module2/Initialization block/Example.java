class Example
{
	int a;
	double b;
	char c;
	
	{
		a =100;
		b=7.3;
		c='Q';
	}
	
	public static void main(String[] args)
	{
		Example obj = new Example();
		System.out.println(obj.a);
		System.out.println(obj.b);
		System.out.println(obj.c);
	}
}