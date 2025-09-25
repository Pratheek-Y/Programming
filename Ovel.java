package programing;

import java.util.Scanner;

public class Ovel {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the character ");
	char lt = sc.next().charAt(0);
	switch(lt) {
	case 'a' :
	case 'e':
	case 'i':
	case 'o':
	case 'u': System.out.println(lt+ " is a vowel");
	break;
	default:
		System.out.println(lt + " is not a vowel");
	}
	
}
}
