import java.util.ArrayList;

// Account class
class Account {
    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Invalid or insufficient balance!");
        }
    }

    public String getAccountDetails() {
        return "Account No: " + accountNumber + ", Holder: " + holderName + ", Balance: " + balance;
    }
}

// Bank class
class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added successfully: " + account.getHolderName());
    }

    public void removeAccount(String accountNumber) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            accounts.remove(acc);
            System.out.println("Account removed: " + accountNumber);
        } else {
            System.out.println("Account not found!");
        }
    }

    public void deposit(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    public void withdraw(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    public void displayAllAccounts() {
        for (Account acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }
    }

    private Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Create accounts
        Account a1 = new Account("101", "Alice", 5000);
        Account a2 = new Account("102", "Bob", 3000);

        // Add accounts to bank
        bank.addAccount(a1);
        bank.addAccount(a2);

        // Perform transactions
        bank.deposit("101", 2000);
        bank.withdraw("102", 1000);

    
        bank.removeAccount("101");

     
        bank.displayAllAccounts();
    }
}
