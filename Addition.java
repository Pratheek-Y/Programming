package programing;

import java.util.Scanner;

public class Addition {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int sum = 0;
	System.out.println("enter the numbers ");
	while(true) {
		int n = sc.nextInt();
		if(n == 0) 
			break;	
		sum = sum + n;
	}
	System.out.println("sum is "+ sum);
}
}
