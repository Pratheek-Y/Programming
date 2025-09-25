package programing;
import java.util.Scanner;
public class Months {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter month number ");
	        int month = sc.nextInt();

	        String[] months = {
	            "Invalid",   
	            "January",  
	            "February",   
	            "March",      
	            "April",     
	            "May",         
	            "June",         
	            "July",        
	            "August",      
	            "September",   
	            "October",      
	            "November",      
	            "December"       
	        };

	        if (month >= 1 && month <= 12) {
	            System.out.println("Month name: " + months[month]);
	        } else {
	            System.out.println("Invalid month number.");
	        }
	    }
	}


