package Lecture4_interfaces_abstract_classes;

import java.util.Calendar;

public class WithdrawalTransaction extends BaseTransaction {
    private BankAccount appliedAccount = null;
    private boolean isReversed = false;
    private double amountNotWithdrawn = 0.0;

    public WithdrawalTransaction(int amount, Calendar date) {
        super(amount, date);
    }

    @Override
    public void printTransactionDetails() {
        System.out.println("Withdrawal Transaction: " + this);
    }

    @Override
    public void apply(BankAccount ba) {
        double currBalance = ba.getBalance();
        if (currBalance >= getAmount()) {
            ba.setBalance(currBalance - getAmount());
            this.appliedAccount = ba;
        } else {
            throw new RuntimeException(
                    new InsufficientFundsException(
                            "Insufficient funds: Available balance is KES " + currBalance + " but requested KES " + getAmount()));
        }
    }

    // Overloaded partial withdrawal method using try-catch-finally.
    public void apply(BankAccount ba, boolean allowPartialWithdrawal) {
        try {
            double currBalance = ba.getBalance();

            if (currBalance <= 0) {
                throw new InsufficientFundsException("Transaction Failed: Account balance is zero or negative.");
            }

            if (currBalance < getAmount()) {
                if (!allowPartialWithdrawal) {
                    throw new InsufficientFundsException(
                            "Insufficient funds: Available balance is KES " + currBalance + " but requested KES " + getAmount());
                }

                amountNotWithdrawn = getAmount() - currBalance;
                ba.setBalance(0);
                this.appliedAccount = ba;

                // Throw to let the assignment-style catch block run
                throw new InsufficientFundsException("Partial Withdrawal Executed: Insufficient funds for full amount.");
            }

            ba.setBalance(currBalance - getAmount());
            this.appliedAccount = ba;
            amountNotWithdrawn = 0.0;
            System.out.println("Full withdrawal successful.");

        } catch (InsufficientFundsException e) {
            System.out.println("Caught Exception: " + e.getMessage());
            if (amountNotWithdrawn > 0) {
                System.out.println("Recorded Unwithdrawn Amount: KES " + amountNotWithdrawn);
            }
        } finally {
            System.out.println("Transaction operation complete. Current Account Balance: KES " + ba.getBalance());
        }
    }

    public double getAmountNotWithdrawn() {
        return amountNotWithdrawn;
    }

    public boolean reverse() {
        if (appliedAccount != null && !isReversed) {
            double currBalance = appliedAccount.getBalance();
            double amountActuallyWithdrawn = getAmount() - amountNotWithdrawn;
            appliedAccount.setBalance(currBalance + amountActuallyWithdrawn);
            isReversed = true;
            System.out.println("Withdrawal transaction successfully reversed.");
            return true;
        }
        System.out.println("Reverse Failed: Transaction was not applied or has already been reversed.");
        return false;
    }
}

