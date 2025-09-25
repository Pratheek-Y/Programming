package programing;

import java.util.Scanner;

public class Digit {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value");
		int num = sc.nextInt();
		if(num/10 < 10)
			System.out.println("the enteres value is digit");
		else
			System.out.println("the entered value is number-1");
	}

}
