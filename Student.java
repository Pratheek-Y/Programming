package programing;

import java.util.Scanner;

public class Student {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the physics marks  ");
	int phy = sc.nextInt();
	System.out.println("enter the chemistry marks ");
	int che = sc.nextInt();
	System.out.println("enter the maths marks ");
	int mat = sc.nextInt();
	System.out.println("enter the biology marks ");
	int bio = sc.nextInt();
	int marks;
	if(phy <= 35 || che <= 35 || mat <= 35 || bio <= 35)
		System.out.println("student is failed ");
	else
		System.out.println("student is passed ");
}
}
