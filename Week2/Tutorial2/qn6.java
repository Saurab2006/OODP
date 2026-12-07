package Week2.Tutorial2;
abstract class Worker {
    String name;
    int employeeId;
    Worker(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    abstract void calculateSalary();
    void getDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
    }
}

class FullTimeEmployee extends Worker {
    double monthlySalary;
    FullTimeEmployee(String name, int employeeId, double monthlySalary) {
        super(name, employeeId);
        this.monthlySalary = monthlySalary;
    }
    @Override
    void calculateSalary() {
        System.out.println("Monthly Salary: " + monthlySalary);
    }
}

class PartTimeEmployee extends Worker {
    double hourlyWage;
    int hoursWorked;
    PartTimeEmployee(String name, int employeeId, double hourlyWage, int hoursWorked) {
        super(name, employeeId);
        this.hourlyWage = hourlyWage;
        this.hoursWorked = hoursWorked;
    }
    @Override
    void calculateSalary() {
        double salary = hourlyWage * hoursWorked;
        System.out.println("Total Salary: " + salary);
    }
}
public class qn6 {
    public static void main(String[] args) {
        FullTimeEmployee f = new FullTimeEmployee("Saurabh", 101, 50000);
        PartTimeEmployee p = new PartTimeEmployee("Sunaina", 102, 200, 80);
        System.out.println("Full Time Employee Details:");
        f.getDetails();
        f.calculateSalary();
        System.out.println("\nPart Time Employee Details:");
        p.getDetails();
        p.calculateSalary();
    }
}
