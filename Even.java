package programing;

import java.util.Scanner;

public class Even {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the number");
	int n = sc.nextInt();
	String str = "even";
	if(n%2!=0)
		str = "odd";
		System.out.println("the number is " + str);
}
}
