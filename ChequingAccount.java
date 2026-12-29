public class ChequingAccount extends Account { // This line defines the ChequingAccount class which extends the Account class.
    /*
    This creates the instance variables needed for this program.
    */
    private static final int MINIMUM_BALANCE = 3000;

    /*
    This constructor calls the constructor from its super class with only
    accountNumber and type.
    */
    public ChequingAccount(String accountNumber, String type) {
        super(accountNumber, type);
    }

    /*
    This constructor calls the constructor froms its super class with only
    accountNumber, balance, and type.
    */
    public ChequingAccount(String accountNumber, double balance, String type) {
        super(accountNumber, balance, type);
    }

    /*
    This method overrides the withdraw method from the super class, everything is the same
    besides the condition for the amount. Chequing accounts allow the user to have overdraft
    so that was implemented here. Besides that the rest is the same, you validate the amount,
    set the balance, add the transaction, and return true. If the amount is invalid return
    false.
    */
    @Override
    public boolean withdraw(double amount) {
        if (getBalance() >= -300 && amount > 0 && ((getBalance() - amount) >= -300)) {
            setBalance(getBalance() - amount);
            addTransaction("Withdrawal", amount * -1);
            return true;
        }
        else {
            return false;
        }
    }

    /*
    This method overrides the endOfMonth method, it checks if the current balance is below the minimum if so it
    charges a 5 dollar fee, and adds a transaction. Also if the balance is below 0 meaning overdraft has been used
    and not paid back another 5 dollar fee is charged, and a transaction is added. 
    */
    @Override
    public void endOfMonth() {
        if (getBalance() < MINIMUM_BALANCE) {
            setBalance(getBalance() - 5);
            addTransaction("Balance Below Minimum Balance (Fee)", -5);
        }

        if (getBalance() < 0) {
            setBalance(getBalance() - 5);
            addTransaction("Overdraft Not Paid Back (Fee)", -5);
        }
    }
}