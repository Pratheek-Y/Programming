package programing;

import java.util.Scanner;

public class Day {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the day number ");
	int day = sc.nextInt();
	switch(day) {
	case 1:System.out.println("Sunday");
	case 2:System.out.println("Monday");
	case 3:System.out.println("Tuesday");
	break;
	case 4:System.out.println("Wednesday");
	case 5:System.out.println("Thursday");
	case 6:System.out.println("Friday");
	case 7:System.out.println("Saturday");
	break;
	default: System.out.println("unmatched day number ");
	}
}
}
