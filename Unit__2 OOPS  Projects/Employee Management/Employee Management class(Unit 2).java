import java.util.Scanner;

interface Payable {
    double calculateSalary();
}

class Salary {

    private double basicPay;
    private double allowance;
    private double deduction;

    Salary(double basicPay, double allowance, double deduction) {
        this.basicPay = basicPay;
        this.allowance = allowance;
        this.deduction = deduction;
    }

    public double getNetSalary() {
        return basicPay + allowance - deduction;
    }
}

class Employee implements Payable {

    private int empId;
    private String empName;
    private Salary salary;

    Employee(int id, String name, Salary salary) {
        empId = id;
        empName = name;
        this.salary = salary;
    }

    public double calculateSalary() {
        return salary.getNetSalary();
    }

    public void displayEmployee() {
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + empName);
        System.out.println("Net Salary    : " + calculateSalary());
    }
}

