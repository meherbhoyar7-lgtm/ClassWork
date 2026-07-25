import java.io.*;
import java.util.*;

class ATM {
    private int pin = 1234;
    private double balance = 10000;

    // Log to file
    void log(String msg) {
        try (FileWriter fw = new FileWriter("transactions.txt", true)) {
            fw.write(msg + "\n");
        } catch (Exception e) {
            System.out.println("Error logging transaction");
        }
    }

    // Authenticate
    boolean authenticate(int userPin) {
        return userPin == pin;
    }

    // Check Balance
    double getBalance() {
        log("Checked balance: " + balance);
        return balance;
    }

    // Withdraw
    boolean withdraw(double amt) {
        if (amt > balance) return false;
        balance -= amt;
        log("Withdrew: " + amt + " | Remaining: " + balance);
        return true;
    }
}

public class ATMSimulator {
    public static void main(String[] args) {

        ATM atm = new ATM();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter PIN: ");
        int userPin = sc.nextInt();

        if (!atm.authenticate(userPin)) {
            System.out.println("Incorrect PIN!");
            return;
        }

        while (true) {
            System.out.println("\n1.Balance  2.Withdraw  3.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Balance: " + atm.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();

                    if (atm.withdraw(amt))
                        System.out.println("Withdrawal Successful!");
                    else
                        System.out.println("Insufficient Balance!");
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
