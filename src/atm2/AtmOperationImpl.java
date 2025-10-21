package atm2;

import java.util.List;

public class AtmOperationImpl implements AtmOperationInterf {

    private int atmNumber;

    public AtmOperationImpl(int atmNumber) {
        this.atmNumber = atmNumber;
    }

    @Override
    public void viewBalance() {
        double balance = DatabaseHelper.getBalance(atmNumber);
        System.out.println("Available Balance: " + balance);
    }

    @Override
    public void withdrawAmount(double withdrawAmount) {
        double balance = DatabaseHelper.getBalance(atmNumber);
        if (withdrawAmount % 500 == 0) {
            if (withdrawAmount <= balance) {
                balance -= withdrawAmount;
                DatabaseHelper.updateBalance(atmNumber, balance);
                DatabaseHelper.addTransaction(atmNumber, "Withdrawal", withdrawAmount);
                System.out.println("Please collect cash: " + withdrawAmount);
                System.out.println("Remaining Balance: " + balance);
            } else {
                System.out.println("Insufficient Balance!");
            }
        } else {
            System.out.println("Please enter amount in multiples of 500");
        }
    }

    @Override
    public void depositAmount(double depositAmount) {
        double balance = DatabaseHelper.getBalance(atmNumber);
        balance += depositAmount;
        DatabaseHelper.updateBalance(atmNumber, balance);
        DatabaseHelper.addTransaction(atmNumber, "Deposit", depositAmount);
        System.out.println(depositAmount + " Deposited Successfully!");
        System.out.println("Available Balance: " + balance);
    }

    @Override
    public void viewMiniStatement() {
        List<String> transactions = DatabaseHelper.getTransactions(atmNumber);
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("Mini Statement:");
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }
}
