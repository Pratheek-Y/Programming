package programing;
import java.util.*;
public class Task {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	do {
		System.out.println("1.send text");
		System.out.println("2.send message");
		System.out.println("3.make a call");
		System.out.println("4.exit");
		int object = sc.nextInt();
		switch(object) {
		case 1: System.out.println("send text");
		        break;
		case 2: System.out.println("send message");
		        break;
		case 3: System.out.println("make a call");
		        break;
		case 4:
			return;
		         default:
		        	 System.out.println("invalid choice");
			
		}
		while(true) {
			
		}
	
	
	
	}
