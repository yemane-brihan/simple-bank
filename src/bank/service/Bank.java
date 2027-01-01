package bank.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import bank.model.Account;
import bank.model.CheckingAccount;
import bank.model.Customer;
import bank.model.SavingsAccount;

public class Bank {

    private static int nextNum = 1001;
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

    public Account oppeningSavingAccount(int customerId,
            BigDecimal openingBalance,
            BigDecimal annualRate) {

        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new IllegalStateException("Customer is not registerd");
        }
        int accountNo = generateAccountNumber();
        Account account = new SavingsAccount(customer.getCustomerName(), accountNo,openingBalance,
                 annualRate);
        customer.addAccount(account);
        accounts.put(accountNo, account);
        return account;
    }

    public Account oppencheckingAccount(int customerId, BigDecimal oppenningBalance,BigDecimal overdraftLimt, BigDecimal monthlyfee) {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new IllegalStateException("Customer is not registered");
        }
        int accountNo = generateAccountNumber();
        Account account =  new CheckingAccount(customer.getCustomerName(),accountNo ,oppenningBalance,overdraftLimt,monthlyfee);

        customer.addAccount(account);
        accounts.put(accountNo, account);
        return account;
    }

    public Account findAccount(int accountNumber) {
        return accounts.get(accountNumber);
    }

    private int generateAccountNumber() {

        int counter = nextNum;
        nextNum++;
        return counter;
    }

}
