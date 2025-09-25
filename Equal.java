package programing;

import java.util.Scanner;

public class Equal {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the value of a ");
		int a = scan.nextInt();
		System.out.println("enter the value of b ");
		int b = scan.nextInt();
		String str = "equal";
		if(a != b)
			str = "not equal";
		System.out.println("the values are "+str);
	}

}
