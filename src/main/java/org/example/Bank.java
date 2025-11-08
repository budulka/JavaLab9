package org.example;

import java.util.concurrent.ThreadLocalRandom;

public class Bank implements Runnable {
    private final Account[] accounts;

    public Bank() {
        this.accounts = new Account[100];
        generateAccounts();
    }

    void transfer(Account from, Account to, double amount) {
        Account first = from.getId() > to.getId() ? from : to;
        Account second = from.getId() > to.getId() ? to : from;
        first.getLock().lock();
        second.getLock().lock();

        try {
            if (from.getBalance() >= amount) {
                from.withdraw(amount);
                to.deposit(amount);
            }
            System.out.println("Transfer done");
        } finally {
            second.getLock().unlock();
            first.getLock().unlock();
        }
    }

    public double getFullBalance() {
        double balance = 0.0;
        for (Account account : accounts) {
            balance += account.getBalance();
        }
        return balance;
    }

    private void generateAccounts() {
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = new Account(i, 1000);
        }
    }
    @Override
    public void run() {
        for  (int i = 0; i < 100; i++) {
            for (Account acc : accounts) {
                ThreadLocalRandom random = ThreadLocalRandom.current();
                double amount =  random.nextDouble() * 1000;
                int id = random.nextInt(100);
                transfer(acc, accounts[id], amount);

            };
        }
    }



}
