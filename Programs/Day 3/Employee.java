public class Employee extends Person {
    private int employeeId;
    private String department;
    private double salary;

    public Employee() {
        this(0, "Not provided", "Not provided", 0, 0);
    }

    public Employee(int employeeId, String name, String department, int age, double salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) {
        if (employeeId > 0) this.employeeId = employeeId;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) {
        if (department != null && !department.trim().isEmpty())
            this.department = department.trim();
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        if (salary >= 0) this.salary = salary;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n----- EMPLOYEE DETAILS -----");
        System.out.println("Name        : " + getName());
        System.out.println("Age         : " + getAge());
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Department  : " + department);
        System.out.printf("Salary      : Rs. %.2f%n", salary);
    }
}
