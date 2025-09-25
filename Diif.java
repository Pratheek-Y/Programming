package programing;

import java.util.Scanner;

public class Diif {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of a ");
		int a = sc.nextInt();
		System.out.println("enter the value of b ");
		int b = sc.nextInt();
		int res = a-b;
        if(res<0)
        res = res * -1;
        System.out.println(res);
}
}
