package programing;

import java.util.Scanner;

public class Vendingmachine {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	do {
		System.out.println("1.check it is prime");
		System.out.println("2.odd or even ");
		System.out.println("3.sum of digits");
		System.out.println("4.exit");
		int choice = sc.nextInt();
		switch(choice) {
		case 1:System.out.println("enter the number ");
		int n= sc.nextInt();
		int count = 1;
		for(int i=1;i<=n/2;i++) {
			if(n%1==0) 
				count ++;
		}
		if(count==2) {
			System.out.println(n+ "is a prime number ");
		}
		else {
			System.out.println(n+ "is not a prime number");
		}
		break;
		case 2: System.out.println("enter the number ");
		int num = sc.nextInt();
		if(num%2==0) {
			System.out.println("it is a even number ");
		}
		else
			System.out.println("it is odd number ");
		break;
		case 3:
		 default:System.out.println("enter the number ");
		 int n1 = sc.nextInt();
		 int sum = 0;
		 while(n1!=0) {
			 int c = n1%10;
			 sum = sum +c;
			 n1 = n1/10;
		 }
		 System.out.println(sum);
		 break;
		 case 4: System.out.println("exit");
		 break;
		}
	}
	while(true);
}
}
