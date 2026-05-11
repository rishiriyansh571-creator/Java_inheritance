class Employee {
    String name;
    int employeeId;
    double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }

    double calculateSalary() {
        return salary;
    }
}


class FullTimeEmployee extends Employee {
    double bonus;

    FullTimeEmployee(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    void displayDetails() {
        super.displayDetails();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }

    double calculateSalary() {
        return salary + bonus;
    }
}


class PartTimeEmployee extends Employee {
    double hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String name, int employeeId, double hoursWorked, double hourlyRate) {
        super(name, employeeId, 0); 
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Total Salary: " + calculateSalary());
    }

    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}


public class EmployeeManagementSystem {
    public static void main(String[] args) {
        FullTimeEmployee fullTimeEmp = new FullTimeEmployee("Alice", 101, 50000, 5000);
        PartTimeEmployee partTimeEmp = new PartTimeEmployee("Bob", 201, 120, 200);

        System.out.println("Full-Time Employee Details:");
        fullTimeEmp.displayDetails();

        System.out.println("\nPart-Time Employee Details:");
        partTimeEmp.displayDetails();
    }
}
