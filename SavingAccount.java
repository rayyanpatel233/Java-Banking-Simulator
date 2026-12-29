public class SavingAccount extends Account { // This line defines the SavingAccount class which extends the Account class. 
    /*
    This creates the instance variables needed for this program.
    */
    private static final double INTEREST_RATE = 0.01;
    private static final int MAX_WITHDRAWAL_LIMIT = 5;
    public int withdrawalCounter = 0;
    
    /*
    This constructor calls the super class constructor with an
    accountNumber and type.
    */
    public SavingAccount(String accountNumber, String type) {
        super(accountNumber, type);
    }

    /*
    This constructor calls the super class constructor with an
    accountNumber, balance, and type.
    */
    public SavingAccount(String accountNumber, double balance, String type) {
        super(accountNumber, balance, type);
    }

    /*
    This method overrides the withdraw method, it starts by calling the withdraw method from the super class,
    if it returns true withdrawalCounter gets incremented, and it returns true. If the withdraw method from
    the super class returns false then this withdraw returns false.
    */
    @Override
    public boolean withdraw(double amount) {
        if (super.withdraw(amount)) {
            withdrawalCounter++;
            return true;
        }
        return false;
    }

    /*
    This method overrides the endOfMonth method, it starts by seeing if the withdrawal limit was exceeded, if it was
    then a 5 dollar fee will be charged and a transaction will be added. After that another transaction will be 
    added for interest rate, interest will be added to the balance, and the withdrawalCounter is rest to 0.
    */
    @Override
    public void endOfMonth() {
        if (withdrawalCounter > MAX_WITHDRAWAL_LIMIT) {
                setBalance(getBalance() - 5);
                addTransaction("Withdrawal Limit Exceeded (Fee)", -5);
            }

        addTransaction("Interest Rate", INTEREST_RATE * getBalance());
        setBalance((INTEREST_RATE * getBalance()) + getBalance());
        withdrawalCounter = 0;
    }
}