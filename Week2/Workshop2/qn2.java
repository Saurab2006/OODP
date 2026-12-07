package Week2.Workshop2;
class Person {
	void displayInfo() {
		System.out.println("I am a Saurabh");
	}
}
class Employee extends Person {
	void displayRole() {
		System.out.println("I am an Employer.");
	}
}
class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Department: Software Developer");
    }
}
public class qn2 {
	public static void main(String[] args) {
		Manager m = new Manager();
        m.displayInfo();
        m.displayRole();
        m.displayDepartment();

	}
}
