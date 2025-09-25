package programing;

import java.util.Scanner;

public class Big {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of a ");
		int a = sc.nextInt();
		System.out.println("enter the value of b ");
		int b = sc.nextInt();
		int big = a;
		if(b>big) {
			big = b;
		System.out.println(b+ "is greater number");
		}
		else
			System.out.println(b+ "is smaller");
}
}
