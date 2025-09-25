package programing;

import java.util.Scanner;

public class Flipkart {
Flipkart(String username,String password){
	System.out.println("User loged in through usrname");
	System.out.println("Searching and placing the order ");
}
Flipkart(long phone,int otp){
	System.out.println("User logedin through phone ");
}
Flipkart(String email){
	System.out.println("User loged in through email");
}
}
class Payment
{
void payment(String UPI) {
	System.out.println("payment done through UPI ");
	System.out.println("congrats your order is placed");
}
void payment(int cardnum) {
	System.out.println("payment done through Card ");
	System.out.println("congrats your order is placed");

}
void payment(double cash) {
	System.out.println("payment done through cash");
	System.out.println("congrats your order is placed");

}
	
}

class Userss
{
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the username ");
	String username = sc.next();
	System.out.println("enter the password ");
	String password = sc.next();
	Flipkart f = new Flipkart(username,password);
	Payment p = new Payment();
	System.out.println("enter the payment mode ");
	int num = sc.nextInt();
	switch(num) {
	case 1: 
		System.out.println("enter the UPI pin");
		int UPIID =sc.nextInt();
	p.payment("123rti");
	break;
	case 2:
		System.out.println("enter the Card pin");
		int pin=sc.nextInt();
	p.payment(123);
	break;
	case 3:
		System.out.println("enter the Cash ");
		int cash=sc.nextInt();
	p.payment(12.09);
	break;
	default: System.out.println("order not placed ");
	break;
	}

}
}