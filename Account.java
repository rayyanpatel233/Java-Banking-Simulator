import java.util.ArrayList; // Imports the ArrayList so it can be used to store transaction history.

public class Account implements Comparable<Account> { // This line defines the Account class which implements the comparable interface.
    /*
    This creates the instance variables needed for this program.
    */
    private double balance;
    private String accountNumber, type;
    private ArrayList<Transaction> transactions;

    /*
    This method define the constructor for this class, it sets the
    accountNumber, type, balance to 0, and also creates the ArrayList for 
    the transaction history.
    */
    public Account(String accountNumber, String type) {
        this.accountNumber = accountNumber;
        this.type = type;
        balance = 0;
        transactions = new ArrayList<Transaction>();
    }

    /*
    This method define the constructor for this class, it sets the
    accountNumber, type, balance to the initial balance given by the
    user, and also creates the ArrayList for the transaction history.
    */
    public Account(String accountNumber, double balance, String type) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.type = type;
        transactions = new ArrayList<Transaction>();
    }

    /*
    This method makes a getter for the accountNumber.
    */
    public String getAccountNumber() {
        return accountNumber;
    }

    /*
    This method makes the getter for the balance.
    */
    public double getBalance() {
        return balance;
    }

    /*
    This method makes the getter for type.
    */
    public String getType() {
        return type;
    }

    /*
    This method is a setter which sets the balance 
    to the amount given.
    */
    public void setBalance(double amount) {
        balance = amount;
    }

    /*
    This method is a setter which adds a transaction to the transaction ArrayList.
    */
    public void addTransaction(String type, double amount) {
        transactions.add(new Transaction(type, amount));
    } 

    /*
    This method is the deposit method, it takes in an amount, validates it and if its good
    it adds it to the balance, adds a transaction to the transactions ArrayList and returns true.
    If the value is invalid it returns false.
    */
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add(new Transaction("Deposit", amount));
            return true;
        }
        else {
            return false;
        }
    }

    /*
    This method is the withdraw method, it takes in an amount, validates it and if its good
    it subtracts it from the balance, adds a transaction to the transactions ArrayList and return true.
    If the amount is invalid it returns false.
    */
    public boolean withdraw(double amount) {
        if (balance >= amount && amount > 0) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount * -1));
            return true;
        }
        else {
            return false;
        }
    }

    /*
    This method is the transfer method which calls the withdraw method first and then the deposit method
    if both returned true then transfer will return true and be completed, otherwise it will return false.
    */
    public boolean transfer(double amount, Account other) { 
        if (this.withdraw(amount) && other.deposit(amount)) {
            return true;
        }
        else {
            return false;
        }
    }

    /*
    This method is the getStatement method which first checks if the size of the transactions ArrayList is 0
    and if it is it returns false. If not then it prints out all the transactions for a given accountNumber and
    returns true;
    */
    public boolean getStatement() {
        if (transactions.size() == 0) {
            return false;
        }

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + String.format("%.2f", balance));
        System.out.println();
        System.out.println("Transactions:");
        System.out.println();
        for (int i = 0; i < transactions.size(); i++) {
            System.out.println(transactions.get(i));
        }

        return true;
    }

    /*
    This method just creates and endOfMonth method but does not do anything, it is here
    so it can be overrided in the other classes.
    */
    public void endOfMonth() {} 

    /*
    This method overrides the toString method from the big o object class
    so I am able to printout the types, accountNumber and balance easily.
    */
    @Override
    public String toString() {
        return "Account Type: " + type + "\nAccount Number: " + accountNumber + "\nBalance: $" + String.format("%.2f", balance); //MIGHT WANT TO ADD TYPE
    }

    /*
    This method overrides the equals method from the big o object class
    so I can compare accounts by their accountNumbers.
    */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Account)) {
            return false;
        }

        Account a1 = (Account) obj;

        return this.accountNumber.equals(a1.accountNumber);
    }

    /*
    This method overrides the compareTo method from the big o objects class
    so I can sort my arrays by balance where the account with highest balance
    comes first then the accounts with equal balances get compared by their
    accountNumbers and then finaly the accounts with the lowest balance. 
    */
    @Override
    public int compareTo(Account a) {
        if (this.balance > a.balance) {
            return -1;
        }

        if (this.balance < a.balance) {
            return 1;
        }
        
        return this.accountNumber.compareTo(a.accountNumber);
    }
}