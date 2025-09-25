package programing;

public class Piller {
void display(int a,char ch) {
	System.out.println(ch);
}
void display(char ch,int a) {
	System.out.println(a);
}
public static void main(String[] args) {
	Piller p = new Piller();
	p.display('a', 1);
	p.display(1, 'c');
}
}

