package bank.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import bank.model.Account;
import bank.model.CheckingAccount;
import bank.model.Customer;
import bank.model.SavingsAccount;
import bank.model.Account;;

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
        if(customer==null){
            throw new IllegalStateException("Customer is not registerd");
        }

        Account account = new SavingsAccount(customer.getCustomerName(), openingBalance,
                generateAccountNumber(), annualRate);
        customer.addAccount(account);
        accounts.put(generateAccountNumber(), account);
        return account;
    }
public Account oppencheckingAccount(int customerId,BigDecimal oppeningBalance,BigDecimal annualRate){
    Customer customer = customers.get(customerId);
    if(customer==null){
        throw new IllegalStateException("Customer is not registered");
    }

    Account account =new CheckingAccount(customer.getCustomerName(), oppeningBalance, 
    generateAccountNumber(), oppeningBalance, annualRate);

    customer.addAccount(account);
    accounts.put(generateAccountNumber(), account);
    
    return account;
}

    public Account findAccount(int accountNumber) {
        return accounts.get(accountNumber);
    }

    public int generateAccountNumber() {
        int counter = nextNum;
        counter++;
        nextNum = counter;

        return counter;
    }

}
