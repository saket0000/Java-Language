class Employee
{
	int eid;
	double ctc;
	Employee(int arg1,double arg2) {
		eid = arg1;
		ctc = arg2;
	}
}

public class Mainclass6
{
	public static void main(String[] args)
	{
		Employee e1 = new Employee(101,5.7);
		System.out.println("Eid : " +e1.eid+"ctc : "+ e1.ctc);
		Employee e2 = new Employee(102,6.5);
		System.out.println("Eid : " +e2.eid+"ctc : "+ e2.ctc);
	}
}