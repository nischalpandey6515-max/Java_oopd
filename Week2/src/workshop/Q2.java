package workshop;


class person{
	void displayInfo() {
		System.out.print("Info");
	}
}
class Employee extends person{
	void displayRole() {
		System.out.print("Role");
	}
	
}
class Manager extends Employee{
	void displayDepartment() {
		System.out.print("Department");
		
	}
}
public class Q2 {
public static void main(String[] args) {
	Manager m = new Manager();
	m.displayRole();
	m.displayInfo();
	m.displayDepartment();
}
}
