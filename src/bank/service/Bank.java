package bank.service;

import java.util.HashMap;
import java.util.Map;
import bank.model.Account;
import bank.model.Customer;

public class Bank {
    private final Map<Integer, Account> accounts = new HashMap<>();
    private final Map<Integer, Customer> customers = new HashMap<>();

    public void addCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("customer must not be null");
        }
        if (customers.containsKey(customer.getCustomerId())) {
            throw new IllegalStateException("customer already exit");
        }

        customers.put(customer.getCustomerId(), customer);
    }

    public Customer findCustomer(int customerId) {
        return customers.get(customerId);
    }

    public void openAccount(Account account, Customer customer) {
        if (account == null) {
            throw new IllegalArgumentException("Account must not null");
        }

        if (customer == null) {
            throw new IllegalArgumentException("Customer must not be null");
        }

        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalStateException("Account aready taken");
        }
        Customer registerd = customers.get(customer.getCustomerId());
        if (registerd== null) {
            throw new IllegalStateException("Customer not registerd");
        }

        accounts.put(account.getAccountNumber(), account);
        customer.addAccount(account);

    }

}
