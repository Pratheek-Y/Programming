package programing;

public class User {
String username;
String password;
	User(Facebook fb){
		System.out.println("enter the usename ");
		System.out.println("enter the password ");
	}
	User(Google g){
		System.out.println("enter the usename ");
		System.out.println("enter the password ");
	}
	User(String fname,String lname,long phone){
		System.out.println("the first name is "+fname);
		System.out.println("the last name is "+lname);
		System.out.println("enter the phone number  "+phone);
		System.out.println("get otp and sign in");
	}
}
class MainUser{
	public static void main(String[] args) {
		User u1 = new User("Ganesh","G",12345678901l);
		System.out.println("-------------------------");
		Facebook fb = new Facebook();
		User u2 = new User(fb);
		System.out.println("-------------------------");
		Google g = new Google();
		User u3 = new User(g);
	}
}
class Facebook{
	this.username = "mukesh";
	this.password = "12ry";
}
class Google{
	
}
