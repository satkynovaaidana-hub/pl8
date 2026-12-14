import java.util.Scanner;

class Employee {
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] employees = new Employee[n];
        double totalSalary = 0;

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            double salary = sc.nextDouble();
            employees[i] = new Employee(name, salary);
            totalSalary += salary;
        }

        double averageSalary = n > 0 ? totalSalary / n : 0;

        for (Employee emp : employees) {
            if (emp.salary > averageSalary) {
                System.out.println(emp.name);
            }
        }
        sc.close();
    }
}