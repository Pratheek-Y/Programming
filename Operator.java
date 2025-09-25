package programing;

import java.util.Scanner;

public class Operator {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the first number ");
	int a = sc.nextInt();
	System.out.println("enter the seccond number ");
	int b = sc.nextInt();
	System.out.println("enter the chracter ");
	char op = sc.next().charAt(0);
	switch(op) {
	case '+': System.out.println("sum is "+ (a+b));
	break;
	case '-': System.out.println("diff is " + (a-b));
	break;
	case '*': System.out.println("product is "+ (a*b));
	break;
	case'/': System.out.println(a/b);
	break;
	case'%' : System.out.println(a%b);
	break;
	default: System.out.println(op);
	}
}
}