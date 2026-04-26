package VirtualThreads.Fintech;

public class Account {
    private final String id;
    private double balance;

    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public synchronized void deposit(double amount) {
        balance += amount;
    }

    public synchronized void withdraw(double amount) {
        if (balance < amount) throw new RuntimeException("Fondos insuficientes");
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}