package programing;

import java.util.Scanner;

public class Sum {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the value of n ");
	int n = sc.nextInt();
	int s1 = getSumOfDigits(n);
	System.out.println("sum of digits is "+ s1);
}
static int getSumOfDigits(int x) {
	int sum = 0;
	while(x != 0) {
	sum = sum + x % 10;
	x= x/10;
	}
	return sum;
}
}
