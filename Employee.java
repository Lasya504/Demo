import java.util.Scanner;

class Employee {
    String empName;
    int empId;
    String empDepartment;
    double empBasicSalary;
    double empGrossSalary;

    // Method to set employee details
    public void setDetails(String name, int id, String dept, double basicSalary) {
        empName = name;
        empId = id;
        empDepartment = dept;
        empBasicSalary = basicSalary;
        calculateGrossSalary();
    }

    // Method to calculate gross salary
    public void calculateGrossSalary() {
        double hra = 0.2 * empBasicSalary; // 20% of basic
        double da = 0.1 * empBasicSalary;  // 10% of basic
        empGrossSalary = empBasicSalary + hra + da;
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Department: " + empDepartment);
        System.out.println("Basic Salary: " + empBasicSalary);
        System.out.println("Gross Salary: " + empGrossSalary);
        System.out.println("------------------------------");
    }
}

public class EmployeeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Employee emp[] = new Employee[n];

        for (int i = 0; i < n; i++) {
            emp[i] = new Employee();

            System.out.println("Enter details for Employee " + (i + 1));
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Basic Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine(); // consume newline

            emp[i].setDetails(name, id, dept, salary);
        }

        System.out.println("--- Employee Details ---");
        for (int i = 0; i < n; i++) {
            emp[i].displayDetails();
        }

        sc.close();
    }
}
