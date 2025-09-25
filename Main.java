package programing;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value ");
		int n = sc.nextInt();
		String str = "positive";
		if(n<0)
		str = "negative";
		System.out.println("entered value is " + str);
	}

}
