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
            throw new IllegalStateException("customer already exits");
        }

        customers.put(customer.getCustomerId(), customer);
    }

    public Customer findCustomer(int customerId) {
        return customers.get(customerId);
    }

    public Account opengSaving(int customerId,
            BigDecimal openingBalance,
            BigDecimal annualRate) {

        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new IllegalStateException("Customer is not registered");
        }
        int accountNo = generateAccountNumber();
        Account account = new SavingsAccount(customer.getCustomerName(), accountNo, openingBalance,
                annualRate);
        customer.addAccount(account);
        accounts.put(accountNo, account);
        return account;
    }

    public Account openchecking(int customerId, BigDecimal oppenningBalance, BigDecimal overdraftLimt,
            BigDecimal monthlyfee) {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new IllegalStateException("Customer is not registered");
        }
        int accountNo = generateAccountNumber();
        Account account = new CheckingAccount(customer.getCustomerName(), accountNo, oppenningBalance, overdraftLimt,
                monthlyfee);

        customer.addAccount(account);
        accounts.put(accountNo, account);

        return account;
    }

    public Account findAccount(int accountNumber) {
        if (accountNumber <= 1000) {
            System.out.println("Incorrect account");
        }
        if (accounts.get(accountNumber) == null) {
            throw new IllegalArgumentException("Account not found");
        }
        return accounts.get(accountNumber);
    }

    private int generateAccountNumber() {
        int counter = nextNum;
        nextNum++;
        return counter;
    }

    public void Transfer(int fromNumber, int toNumber, BigDecimal amount) {
        Account foundWith = findAccount(fromNumber);
        Account foundDeposit = findAccount(toNumber);
        if (foundWith.getAccountNumber() == foundDeposit.getAccountNumber()) {
            throw new IllegalStateException("Trasfer to the same account is not allowed");
        }
        foundWith.withdraw(amount);
        foundDeposit.deposit(amount);

    }

}
