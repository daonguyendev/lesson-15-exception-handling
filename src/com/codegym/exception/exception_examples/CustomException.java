package com.codegym.exception.exception_examples;

// Create custom exception to report error 
// when withdrawing money exceeding balance
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance = 5000;

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance to withdraw " + amount + " VND");
        }
        balance -= amount;
        System.out.println("Withdrawal successful: " + amount + " | Remaining balance: " + balance);
    }
}

public class CustomException {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        try {
            account.withdraw(7000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Business error: " + e.getMessage());
        }
    }
}
