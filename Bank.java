import java.util.*;

public class Bank {

    private Map<Integer, Account> accounts;

    public Bank() {
        accounts = FileManager.load();
    }

    public void createAccount(int accNo, String name, double balance) {

        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }

        accounts.put(accNo, new Account(accNo, name, balance));
        FileManager.save(accounts);

        System.out.println("Account created successfully!");
    }

    public void deposit(int accNo, double amount) {
        Account acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        acc.deposit(amount);
        FileManager.save(accounts);
    }

    public void withdraw(int accNo, double amount) {
        Account acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        acc.withdraw(amount);
        FileManager.save(accounts);
    }

    public void showAccount(int accNo) {
        Account acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        acc.display();
    }
}