import java.util.Scanner;
class BankAccount {
 private String accountHolderName;
 private int accountNumber;
 private double balance;
 private final double MIN_BALANCE = 1000;
 BankAccount(String name, int accNo, double initialBalance) {
 accountHolderName = name;
 accountNumber = accNo;
 if (initialBalance >= MIN_BALANCE) {
 balance = initialBalance;
 } else {
 balance = MIN_BALANCE;
 System.out.println("Initial balance is less than minimum balance.");
 System.out.println("Balance set to minimum balance: " + MIN_BALANCE);
 }
 }
 public void deposit(double amount) {
 if (amount > 0) {
 balance = balance + amount;
 System.out.println("Deposit successful!");
 } else {
 System.out.println("Invalid deposit amount!");
 }
 }

 public void withdraw(double amount) {
 if (amount <= 0) {
 System.out.println("Invalid withdrawal amount!");
 } else if (balance - amount < MIN_BALANCE) {
 System.out.println("Withdrawal denied!");
 System.out.println("Minimum balance of " + MIN_BALANCE + " must be maintained.");
 } else {
 balance = balance - amount;
 System.out.println("Withdrawal successful!");
 }
 }
 public void displayDetails() {
 System.out.println("Account Holder : " + accountHolderName);
 System.out.println("Account Number : " + accountNumber);
 System.out.println("Balance : " + balance);
 }
}
