package programing;

public class Oper {
	int number;
	int countDigits() {
		int count = 0,temp = number;
		do {
		temp = temp/10;
		count++;
		}while(temp!=0);
		return count;
	}
	int sumOfDigits() {
		int sum = 0,temp=number;
		do {
			sum = sum+temp%10;
			temp = temp/10;
		}while(temp!=0);
		return sum;
	}
	int productOfDigits() {
		int product = 1,temp = number;
		do {
			int d = temp%10;
			product = product*d;
			temp = temp/10;
		}while(temp!=0);
		return product;
	}
	int averageOfDigits() {
		int sum = 0,count=0,temp = number;
		do {
			count++;
			int d = temp%10;
			sum = sum+d;
			temp = temp/10;
		}while(temp!=0);
		return sum/count;
	}
	int largeOfDigits() {
		int bigd=9,temp = number;
		while(temp!=0) {
			int d = temp%10;
			if(d>bigd)
				bigd = d;
			temp = temp/10;
		}
		return bigd;
	}
	int smallOfDigits() {
		int smalld= 9,temp = number;
		while(temp!=0) {
			int d = temp%10;
			if(d<smalld)
				smalld = d;
			temp=temp/10;
		}
		return smalld;
	}
}
class MainOperations{
	public static void main(String[] args) {
	Oper op = new Oper();
	op.number = 2896;
	System.out.println(op.countDigits());
	System.out.println(op.productOfDigits());
	System.out.println(op.sumOfDigits());
	System.out.println(op.averageOfDigits());
	System.out.println(op.largeOfDigits());
	System.out.println(op.smallOfDigits());
	
}
}