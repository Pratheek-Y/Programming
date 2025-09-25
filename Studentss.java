package programing;

public class Studentss {
int id;
String name;
Course cr;
Studentss(int id,String name,Course cr){
	this.id=id;
	this.name=name;
	this.cr=cr;
}	
	void studentInfo() {
		System.out.println("id is "+id);
		System.out.println("name is "+name);
        cr.cInfo();
	}

}
class Course{
	String cname;
	double cprice;
	
	Course(String cname,double cprice){
		this.cname=cname;
		this.cprice=cprice;
	}
	void cInfo() {
		System.out.println(cname);
		System.out.println(cprice);
	}
}
class MainStudent{
	public static void main(String[] args) {
		Course c = new Course("JFS",12000.0);
		Studentss s1 = new Studentss(1,"Rama",c);
		Studentss s2 = new Studentss(2,"Bheema",c);
		Studentss s3 = new Studentss(3,"Arjuna",c);
		s1.studentInfo();
		System.out.println();
		s2.studentInfo();
		System.out.println();
		s3.studentInfo();
		
	}
}
