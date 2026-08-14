import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        double annualSalary = salary * 12;
        double bonus;
        String eligibility;

        if (salary >= 30000) {
            bonus = annualSalary * 0.10;
            eligibility = "Eligible";
        } else {
            bonus = 0;
            eligibility = "Not Eligible";
        }

        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Monthly Salary: ₹" + salary);
        System.out.println("Annual Salary: ₹" + annualSalary);
        System.out.println("Bonus: ₹" + bonus);
        System.out.println("Bonus Eligibility: " + eligibility);
        System.out.println();
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee[] employees = new Employee[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter Employee " + (i + 1) + " details:");

            System.out.print("Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Name: ");
            String name = sc.next();

            System.out.print("Monthly Salary: ");
            double salary = sc.nextDouble();

            employees[i] = new Employee(id, name, salary);
        }

        System.out.println("\n--- EMPLOYEE DETAILS ---");

        for (int i = 0; i < 5; i++) {
            employees[i].display();
        }

        sc.close();
    }
}