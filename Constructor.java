package programing;

public class Constructor {
public static void main(String[] args) {
	Circle c = new Circle(10.3);
	c.displayInfo();
	System.out.println("-------------");
	Rectangle r = new Rectangle(20.0,30.2);
	r.displayInfo();
}
	
	
}
class Circle{
	final static float pi = 3.14f;
	double radius;
	Circle(double rad){
		radius = rad;
	}
	void displayInfo() {
		System.out.println("radius is "+radius);
		System.out.println("area is "+pi*radius*radius);
		System.out.println("circumference is "+2*pi*radius);
	}
}
class Rectangle{
	double l;
	double b;
	Rectangle(double len,double bre){
		l = len;
		b = bre;
	}
	void displayInfo() {
		System.out.println("length is "+ l);
		System.out.println("breadth is "+b);
		System.out.println("area of rectangle is "+l*b);
		System.out.println("perimeter of rectangle is "+(2+(l*b)));
	}
}

