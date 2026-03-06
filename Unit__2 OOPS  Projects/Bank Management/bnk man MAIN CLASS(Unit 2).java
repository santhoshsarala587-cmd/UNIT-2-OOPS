public class Main {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter Account Holder Name: ");
 String name = sc.nextLine();
 System.out.print("Enter Account Number: ");
 int accNo = sc.nextInt();
 System.out.print("Enter Initial Balance: ");
 double balance = sc.nextDouble();
 BankAccount account = new BankAccount(name, accNo, balance);
 int choice;
 do {
 System.out.println("\n--- BANK MENU ---");
 System.out.println("1. Deposit");
 System.out.println("2. Withdraw");
 System.out.println("3. Display Details");
 System.out.println("4. Exit");
 System.out.print("Enter choice: ");
 choice = sc.nextInt();
 if (choice == 1) {
 System.out.print("Enter deposit amount: ");
 double amount = sc.nextDouble();
 account.deposit(amount);
 } else if (choice == 2) {
 System.out.print("Enter withdraw amount: ");
 double amount = sc.nextDouble();
 account.withdraw(amount);
 } else if (choice == 3) {
 account.displayDetails();
 } else if (choice == 4) {
 System.out.println("Program exited");
 } else {
 System.out.println("Invalid choice!");
 }
 } while (choice != 4);
 sc.close();
 }
}
