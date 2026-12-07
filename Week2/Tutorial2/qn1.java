package Week2.Tutorial2;
class Person {
    String name;
    int age;
}
class Employee extends Person {
    int employeeId;
    Employee(String n, int a, int id) {
        name = n;
        age = a;
        employeeId = id;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
    }
}
public class qn1 {
    public static void main(String[] args) {
        Employee e = new Employee("Saurabh", 20, 500);
        e.display();
    }
}
