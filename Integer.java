package programing;

import java.util.Scanner;

public class Integer {
 public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	System.out.println("enter the number ");
	int n = scan.nextInt();
	if(n>9 && n<=99 || n<-9 && n>-100)
		System.out.println(n +" is a two digit");
	else
		System.out.println(n+ "not a two digit ");
}
}
