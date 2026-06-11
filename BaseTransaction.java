package Lecture4_interfaces_abstract_classes;

import java.util.Calendar;

public abstract class BaseTransaction implements TransactionInterface {
    private final int amount;
    private final Calendar date;
    private final String transactionID;

    /**
     * BaseTransaction Constructor
     * @param amount an integer
     * @param date must be a Calendar object
     */
    public BaseTransaction(int amount, Calendar date) {
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        this.amount = amount;
        this.date = (Calendar) date.clone(); // Defensive copying
        int uniq = (int) (Math.random() * 10000);
        this.transactionID = date.getTimeInMillis() + "_" + uniq;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public Calendar getDate() {
        return (Calendar) date.clone(); // Defensive copying
    }

    @Override
    public String getTransactionID() {
        return transactionID;
    }

    @Override
    public void printTransactionDetails() {
        System.out.println("===== TRANSACTION DETAILS =====");
        System.out.println("Transaction ID: " + transactionID);
        System.out.println("Amount: KES " + amount);
        System.out.println("Date: " + date.getTime());
    }

    @Override
    public void apply(BankAccount ba) {
        // Base transaction execution log
        System.out.println("Notice: A generic transaction base log of KES " + amount + " has been registered.");
    }

    public boolean reverse() {
        System.out.println("Generic base transaction cannot be reversed.");
        return false;
    }
}

