package VirtualThreads.Fintech;

import java.util.concurrent.*;

public class BankService {

    final ConcurrentHashMap<String, Account> accounts = new ConcurrentHashMap<>();

    public void createAccount(String id, double balance) {
        accounts.put(id, new Account(id, balance));
    }

    public void transfer(String fromId, String toId, double amount) {
        Account from = accounts.get(fromId);
        Account to = accounts.get(toId);

        synchronized (from) {
            synchronized (to) {
                from.withdraw(amount);
                simulateIO(); // DB call
                to.deposit(amount);
            }
        }
    }

    private void simulateIO() {
        try {
            Thread.sleep(100); // Simula llamada a base de datos
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}