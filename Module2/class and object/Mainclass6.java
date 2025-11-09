class LoginPage
{
	String username;
	String password;
	void login()
	{
		System.out.println("Login with username and password");
	}
	void createAccount()
	{
		System.out.println("Redirect to signup page");
	}
	void forgotPassword()
	{
		System.out.println("password recovery option");
	}
}

public class Mainclass6
{
	public static void main(String [] args)
	{
		LoginPage l1 = new LoginPage();
		l1.username = "Kumar";
		l1.password = "kumar123";
		l1.login();
		
		LoginPage l2 = new LoginPage();
		l2.username = "Raja";
		l2.password = "kumar123";
		l2.forgotPassword();
		
	     LoginPage l3 = new LoginPage();
		 l3.createAccount();
	}
	
}