public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Pay: ");
        double basic = sc.nextDouble();

        System.out.print("Enter Allowance: ");
        double allowance = sc.nextDouble();

        System.out.print("Enter Deduction: ");
        double deduction = sc.nextDouble();

        Salary salary = new Salary(basic, allowance, deduction);

        Employee emp = new Employee(id, name, salary);

        System.out.println("\n--- EMPLOYEE PAYROLL DETAILS ---");
        emp.displayEmployee();

        sc.close();
    }
}