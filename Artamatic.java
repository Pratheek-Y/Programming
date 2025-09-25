package programing;

public class Artamatic {
int v1 = 10;
int v2 = 20;
void add() {
	int res = v1+v2;
	System.out.println(res);
}
void sub() {
	int res = v1-v2;
	System.out.println(res);
}
void mul() {
	int res = v1*v2;
	System.out.println(res);
}
void div() {
	int res = v1%v2;
	System.out.println(res);
}
}
class Operations{
	public static void main(String[] args) {
		Artamatic a = new Artamatic();
		a.add();
		a.sub();
		a.mul();
		a.div();
	}
}
