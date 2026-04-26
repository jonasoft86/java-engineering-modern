package VirtualThreads.Fintech;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {  
        
        BankService bank = new BankService();
        bank.createAccount("A", 1000);
        bank.createAccount("B", 1000);

        ExecutorService executor = Executors.newCachedThreadPool();

        for (int i = 0; i < 10_000; i++) {
            final int requestId = i;
            executor.submit(() -> {
                System.out.println("Request " + requestId + " iniciada");
                bank.transfer("A", "B", 1);
            });
        }

        System.out.println("Saldo final A: " + bank.accounts.get("A").getBalance());
        System.out.println("Saldo final B: " + bank.accounts.get("B").getBalance());
        executor.shutdown();
    }
}
