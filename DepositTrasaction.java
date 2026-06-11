package Lecture4_interfaces_abstract_classes;

import java.util.Calendar;

public class DepositTrasaction extends BaseTransaction {

    public DepositTrasaction(int amount, Calendar date) {
        super(amount, date);
    }

    // Method to print a transaction receipt or details
    public void printTransactionDetails() {
        System.out.println("Deposit Trasaction: " + this);
    }

    public void apply(BankAccount ba) {
        double currBalance = ba.getBalance();
        double newBalance = currBalance + getAmount();
        ba.setBalance(newBalance);
    }

    public boolean reverse() {
        System.out.println("Deposit transactions cannot be reversed.");
        return false;
    }
}

