// Abstract Base Class (Abstraction)
abstract class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void displayRole();
}

// Subclass inheriting from Person (Inheritance)
class Employee extends Person {
    private int empId;
    private String department;
    private double salary;

    public Employee(int empId, String name, int age, String department, double salary) {
        super(name, age); // Calling parent constructor
        this.empId = empId;
        this.department = department;
        this.salary = salary;
    }

    public void applyIncrement(double percentage) {
        this.salary += this.salary * (percentage / 100.0);
    }

    @Override
    public void displayRole() {
        System.out.println("Employee ID: " + empId + " | Name: " + name +
                           " | Age: " + age + " | Dept: " + department +
                           " | Salary: Rs. " + salary);
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee emp = new Employee(501, "Priya Verma", 26, "Backend Engineering", 55000.0);
        emp.displayRole();
        emp.applyIncrement(10);
        System.out.println("After 10% Increment:");
        emp.displayRole();
    }
}
