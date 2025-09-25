package programing;

import java.util.Scanner;

public class Health {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the weight of a person in kg");
	float weight = sc.nextFloat();
	System.out.println("enter the height of a person in m");
	float height = sc.nextFloat();
	float BMI = weight/height * height;
	if(BMI >= 10.5 && BMI <= 24.5)
		System.out.println("the person is healthy");
	else
		System.out.println("the person in not healthy");
}
}
