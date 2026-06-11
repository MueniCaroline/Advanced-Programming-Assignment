package Lecture4_interfaces_abstract_classes;


import Lecture4_interfaces_abstract_classes.*;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class Main {

    public static void testFinancialSystem() {
        System.out.println("==================================================");
        System.out.println("STARTING TEST: BANKING TRANSACTION SYSTEM");
        System.out.println("==================================================\n");

        // 1. Initialize a BankAccount with an initial balance of KES 5000.0
        BankAccount account = new BankAccount(5000.0);
        Calendar transactionDate = new GregorianCalendar();
        System.out.println("Initial Account Balance: KES " + account.getBalance());
        System.out.println("--------------------------------------------------\n");

        // 2. Test DepositTransaction functionality
        System.out.println("--- TESTING DEPOSIT TRANSACTION ---");
        DepositTrasaction deposit = new DepositTrasaction(2500, transactionDate);
        deposit.printTransactionDetails();
        deposit.apply(account);
        System.out.println("Account Balance after Deposit: KES " + account.getBalance());

        // Attempting to reverse a deposit (Should return false and fail)
        System.out.print("Attempting Reversal: ");
        deposit.reverse();
        System.out.println("--------------------------------------------------\n");

        // 3. Test WithdrawalTransaction (Standard Apply via polymorphism and casting)
        System.out.println("--- TESTING STANDARD WITHDRAWAL TRANSACTION VIA CASTING ---");
        WithdrawalTransaction withdrawal1 = new WithdrawalTransaction(3000, transactionDate);

        // Upcasting subtype object to its Base type object reference
        BaseTransaction baseRef = (BaseTransaction) withdrawal1;
        baseRef.printTransactionDetails();

        // Testing the standard apply() method that uses the throws keyword
        try {
            System.out.println("Executing standard withdrawal of KES 3000...");
            baseRef.apply(account); // Late binding executes WithdrawalTransaction's apply
            System.out.println("Account Balance after Withdrawal: KES " + account.getBalance());
        } catch (Exception e) {
            System.out.println("Caught Expected Error: " + e.getMessage());
        }

        // Test Reversal on the withdrawal (Should return true and restore the balance)
        System.out.println("\nTesting Reversal of the KES 3000 Withdrawal...");
        baseRef.reverse();
        System.out.println("Account Balance after Reversal: KES " + account.getBalance());
        System.out.println("--------------------------------------------------\n");

        // 4. Test Insufficient Funds Exception (Standard application throwing exception)
        System.out.println("--- TESTING INSUFFICIENT FUNDS EXCEPTION (THROW) ---");
        WithdrawalTransaction expensiveWithdrawal = new WithdrawalTransaction(10000, transactionDate);

        try {
            System.out.println("Attempting to withdraw KES 10000 from balance of KES " + account.getBalance() + "...");
            expensiveWithdrawal.apply(account);
        } catch (RuntimeException re) {
            Throwable c = re.getCause();
            if (c instanceof InsufficientFundsException e) {
                System.out.println("Success! Exception caught in Main: " + e.getMessage());
            } else {
                System.out.println("Caught Expected Error: " + re.getMessage());
            }
        }
        System.out.println("Account Balance remains: KES " + account.getBalance());
        System.out.println("--------------------------------------------------\n");

        // 5. Test Overloaded Partial Withdrawal Method (Internal try-catch-finally handling)
        System.out.println("--- TESTING OVERLOADED PARTIAL WITHDRAWAL ---");
        WithdrawalTransaction partialWithdrawal = new WithdrawalTransaction(9000, transactionDate);

        System.out.println("Attempting partial withdrawal of KES 9000 when balance is KES " + account.getBalance() + "...");
        // Triggers the overloaded signature containing the internal try-catch-finally
        partialWithdrawal.apply(account, true);

        // Reversing the partial withdrawal transaction to confirm correctness
        System.out.println("\nTesting Reversal of the Partial Withdrawal...");
        partialWithdrawal.reverse();
        System.out.println("Account Balance after Reversing Partial Withdrawal: KES " + account.getBalance());
        System.out.println("==================================================");
    }

    public static void main(String[] args) {
        // Execute the centralized banking transaction system verification tests
        testFinancialSystem();
    }
}