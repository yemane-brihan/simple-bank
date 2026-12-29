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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Account))
            return false;
        for (Account a : accounts) {
            if (a == o)
                return true;
            a = (Account) o;

        }
        return this.equals(o);

    }

    public void addAccountToList() {

    }

    public String getCustomerName() {
        return customerName;
    }

    public int getCustomerId() {
        return custometId;
    }

    public List<Account> getAccount() {
        return Collections.unmodifiableList(accounts);
    }

    public String toString() {
        return "Name " + customerName + " Id: " + customerName;
    }

}
