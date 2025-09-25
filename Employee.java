package programing;

public class Employee {
int id;
String name;
double salary;
Employee(int id,String name,double salary){
	this.id = id;
	this.name = name;
	this.salary = salary;
}
Employee(int id,double salary,String name){
	this.id = id;
	this.salary = salary;
	this.name = name;
}
Employee(String name,int id,double salary){
	this.name = name;
	this.id = id;
	this.salary = salary;
}
Employee(double salary,String name,int id){
	this.salary= salary;
	this.name=name;
	this.id=id;
}
Employee(double salary,int id,String name){
	this.salary=salary;
	this.id=id;
	this.name=name;
}
Employee(String name,double salary,int id){
	this.name=name;
	this.salary=salary;
	this.id=id;
}
void employeeInfo() {
	System.out.println("id = " +id);
	System.out.println("name = " +name);
	System.out.println("salary = " +salary);
}

}
class MainEmployee{
	public static void main(String[] args) {
		Employee e1 = new Employee(1,"Ganesh",12000.0);
		e1.employeeInfo();
		
			}
}
