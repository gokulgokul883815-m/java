public class Q3_EmployeePayrollManagement {
    static int nextEmployeeId = 1001;
    static int totalEmployees = 0;

    int employeeId;
    String name;
    double salary;

    Q3_EmployeePayrollManagement(String name, double salary) {
        this.employeeId = nextEmployeeId++;
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    void display() {
        System.out.printf("ID: %d, Name: %s, Salary: Rs. %.2f%n", employeeId, name, salary);
    }

    static void displayTotalEmployees() {
        System.out.println("Total employees: " + totalEmployees);
    }

    public static void main(String[] args) {
        Q3_EmployeePayrollManagement e1 = new Q3_EmployeePayrollManagement("Arun", 25000);
        Q3_EmployeePayrollManagement e2 = new Q3_EmployeePayrollManagement("Bala", 28000);
        Q3_EmployeePayrollManagement e3 = new Q3_EmployeePayrollManagement("Cathy", 32000);
        Q3_EmployeePayrollManagement e4 = new Q3_EmployeePayrollManagement("Divya", 30000);
        Q3_EmployeePayrollManagement e5 = new Q3_EmployeePayrollManagement("Eshan", 35000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();
        displayTotalEmployees();
    }
}
