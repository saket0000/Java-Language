class Account
{
	long accNum;
	double accBal;
	void withdraw(double amt)
	{
		accBal -= amt;
		System.out.println("Withdrawal from " + accNum+" Sucess");
		System.out.println("available Balance "+accBal);
	}
	void deposit(double amt)
	{
		accBal += amt;
		System.out.println("Withdrawal from " + accNum+" Sucess");
		System.out.println("available Balance "+accBal);
		
	}
}

public class Mainclass5
{
	public static void main(String[] args)
	{
		Account a1 = new Account();
		a1.accNum = 123456789l;
		a1.accBal = 10000.0;
		a1.withdraw(2000.0);
		a1.deposit(500.0);
		
		Account a2 = new Account();
		a2.accNum = 123456789l;
		a2.accBal = 10000.0;
		a2.deposit(3000.0);
		a2.withdraw(1500.0);
	}
}