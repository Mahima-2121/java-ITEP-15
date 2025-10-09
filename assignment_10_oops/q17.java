class Employee {
    private int empNo;
    private double salary;
    private static double totalSalary = 0;
    private static int empCount = 0;

    // Parameterized constructor
    public Employee(double salary) {
        empCount++;
        this.empNo = empCount;   // Auto increment employee number
        this.salary = salary;
        totalSalary += salary;
    }

    // Display employee info
    public void display() {
        System.out.println("Employee No: " + empNo + ", Salary: " + salary);
    }

    // Class method to display total employees and total salary
    public static void displayTotal() {
        System.out.println("Total Employees: " + empCount);
        System.out.println("Total Salary of all Employees: " + totalSalary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(25000);
        Employee e2 = new Employee(30000);
        Employee e3 = new Employee(40000);

        e1.display();
        e2.display();
        e3.display();

        Employee.displayTotal();
    }
}
