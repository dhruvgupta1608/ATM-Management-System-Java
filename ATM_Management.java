//ATM MANAGEMENT SYSTEM 

import java.util.Scanner;

class ATM {
    int pin = 1234;
    double balance = 10000;

    void start() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin != pin) {
            System.out.println("Incorrect PIN!");
            return;
        }

        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Balance Check");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: ₹" + balance);
                    break;

                case 2:
                    System.out.print("Enter Deposit Amount: ");
                    double deposit = sc.nextDouble();
                    balance += deposit;
                    System.out.println("Money Deposited Successfully.");
                    break;

                case 3:
                    System.out.print("Enter Withdraw Amount: ");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Please Collect Your Cash.");
                    } else {
                        System.out.println("Insufficient Balance.");
                    }
                    break;

                case 4:
                    System.out.println("Thank You for Using ATM.");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}

public class ATM_Management {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.start();
    }
}