package programing;

import java.util.Scanner;

public class Equals {
	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	System.out.println("enter the value of a ");
	int a = scan.nextInt();
	System.out.println("enter the value of b ");
	int b = scan.nextInt();
	if(a == b)
		System.out.println("the values are equal");
	else
		System.out.println("the values are not equal");

}}
