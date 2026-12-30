package bank.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer {
    private final ArrayList<Account> accounts = new ArrayList<>();
    private final int custometId;
    private final String customerName;

    public Customer(String customerName, int customerId) {

        if (customerId <= 0) {
            throw new IllegalArgumentException("Id must not be negative");
        }

        if (customerName == null || customerName.trim() == "") {
            throw new IllegalArgumentException("Customer name must not null");
        }
        this.customerName = customerName;
        this.custometId = customerId;

    }

    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account must not be null");
        }
        Account existing = searchAccount(account.getAccountNumber());
        if (existing != null) {
            throw new IllegalStateException("Account already exit");
        }
        accounts.add(account);
    }

    public Account searchAccount(int accountNumber) {
        for (Account a : accounts) {
            if (accountNumber == a.getAccountNumber()) {
                return a;
            }
        }
        return null;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getCustomerId() {
        return custometId;
    }

    public List<Account> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public String toString() {
        return "Name " + customerName + " Id: " + customerName;
    }

}
