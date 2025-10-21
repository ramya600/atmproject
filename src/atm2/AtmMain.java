package atm2;

import java.util.Scanner;

public class AtmMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to ATM Machine!");
        System.out.print("Enter ATM Number: ");
        int atmNumber = sc.nextInt();
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (DatabaseHelper.validateUser(atmNumber, pin)) {
            AtmOperationInterf atmOp = new AtmOperationImpl(atmNumber);
            while (true) {
                System.out.println("\n1. View Balance");
                System.out.println("2. Withdraw");
                System.out.println("3. Deposit");
                System.out.println("4. Mini Statement");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> atmOp.viewBalance();
                    case 2 -> {
                        System.out.print("Enter amount to withdraw: ");
                        double amt = sc.nextDouble();
                        atmOp.withdrawAmount(amt);
                    }
                    case 3 -> {
                        System.out.print("Enter amount to deposit: ");
                        double amt = sc.nextDouble();
                        atmOp.depositAmount(amt);
                    }
                    case 4 -> atmOp.viewMiniStatement();
                    case 5 -> {
                        System.out.println("Thank you for using ATM Machine. Goodbye!");
                        sc.close();
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            }
        } else {
            System.out.println("Invalid ATM Number or PIN.");
            sc.close();
        }
    }
}
