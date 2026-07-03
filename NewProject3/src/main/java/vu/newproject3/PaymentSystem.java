
package vu.newproject3;


public class PaymentSystem {
    // 1. Custom Checked Exception (Extends standard Exception class)
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// 2. Class demonstrating the withdraw method implementation

    private double balance = 1000.00; // Shared resource tracking variable

    // The method MUST explicitly declare 'throws' because it is a checked exception
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > this.balance) {
            throw new InsufficientFundsException("Transaction denied: Insufficient funds available.");
        }
        this.balance -= amount;
        System.out.println("Withdrawal successful. New balance: $" + this.balance);
    }
}

    

