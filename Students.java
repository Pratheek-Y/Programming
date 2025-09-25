package programing;

public class Students {
static int clgid;
int stdid;
String name;
float perc;
void studentInfo() {
	System.out.println(clgid+","+stdid+","+name+","+perc);
}
}
class Mainstudent{
	public static void main(String[] args) {
		Students.clgid = 123;
		Students s1 = new Students();
		s1.stdid = 10;
		s1.name = "mukesh";
		s1.perc = 88.2f;
		s1.studentInfo();
		Students s2 = new Students();
		s2.stdid = 20;
		s2.name = "sukesh";
		s2.perc = 86.2f;
		s2.studentInfo();
		Students s3 = new Students();
		s3.stdid = 30;
		s3.name = "rukesh";
		s3.perc = 90.2f;
		s3.studentInfo();
		
		
		
	}
}
