import java.util.ArrayList; // Imports the ArrayList so it can be used to store accounts.
import java.util.Arrays; // Imports the Arrays so it can be used to sort and return the accounts.

public class Bank { // This line defines the Bank class.
    /*
    This creates the instance variables needed for this program.
    */
    private ArrayList<Account> accounts;
    private String accountNumber = "10000000"; 

    /*
    This method defines the constructor for this class, it creates a an ArrayList which can store all the accounts made. 
    */
    public Bank() {
        accounts = new ArrayList<Account>();
    }

    /*
    This method returns the accountNumber of the account that was just created by the user.
    */
    public int getAccountNumber() {
        return Integer.parseInt(accountNumber) - 1;
    }

    /*
    This method retuns the size of the accounts ArrayList, it gets used to print out all the accounts 
    after the endOfMonth process have been done.
    */
    public int getSize() {
        return accounts.size();
    }

    /*
    This method takes in an accountNumber from the user and tries to find it in the accounts ArrayList,
    if it is found it returns the account object so you can you it for deposits and more, if it is not
    found it returns null.
    */
    public Account findAccount(String accountNumber) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(accountNumber)) {
                return accounts.get(i);
            }
        }
        return null;
    }

    /*
    This method allows the user to create either a chequing or savings account, It starts by checking if the user wants
    a chequing or savings accounts. The process is pretty much the same you start by making a variable of type account
    but not yet setting, then you check if the amount was 0 you call the constructor with only accountNumber and type,
    if amount is not 0 it calls the constructor with accountNumber, amount, and types. Depending on if the user wnated
    a chequing or savings account it creates the correct accounts. After this the accountNumber is incremented,
    the account that gets created gets added to the accounts ArrayList and then returns true. If an invalid types was
    given it returns false.
    */
    public boolean openAccount(String type, double amount) {
        if (type.equals("Chequing Account")) {
            Account c1;

            if (amount == 0) {
                c1 = new ChequingAccount(accountNumber, type);
            }
            else {
                c1 = new ChequingAccount(accountNumber, amount, type);
            }

            accountNumber = String.valueOf(Integer.parseInt(accountNumber) + 1);
            accounts.add(c1);
            return true;
        }
        else if (type.equals("Saving Account")) {
            Account c1;

            if (amount == 0) {
                c1 = new SavingAccount(accountNumber, type);
            }
            else {
                c1 = new SavingAccount(accountNumber, amount, type);
            }

            accountNumber = String.valueOf(Integer.parseInt(accountNumber) + 1);
            accounts.add(c1);
            return true;
        }
        else {
            return false;
        }
    }

    /*
    This method allows the user to close accounts, it takes in an accountNumber, searches through the 
    accounts ArrayList, if it find the account it removes it and returns true, or if the accounts
    was not found it returns false.
    */
    public boolean closeAccount(String accountNumber) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(accountNumber)) {
                accounts.remove(i);
                return true;
            }
        }
        return false;
    }

    /*
    This method creates and account array called sortedAccounts with the size of the accounts ArrayList, then it sets each elements
    in the sortedAccounts with the elements from the accounts ArrayList, then the sort method gets called on the sortedAccounts and
    that array gets returned. This allows me to show the user their accounts in order from highest to lowest balance.
    */
    public Account[] sortAccount() {
        Account[] sortedAccounts = new Account[accounts.size()];

        for (int i = 0; i < accounts.size(); i++) {
            sortedAccounts[i] = accounts.get(i);
        }

        Arrays.sort(sortedAccounts);

        return sortedAccounts;
    }

    /*
    This method creates and account array called unSortedAccounts with the size of the accounts ArrayList, then it sets each elements
    in the unSortedAccounts with the elements from the accounts ArrayList, then the unSortedAccounts gets returned. 
    This allows me to show the user their accounts in the endOfMonthProcess.
    */
    public Account[] unSortedAccount() {
        Account[] unSortedAccounts = new Account[accounts.size()];

        for (int i = 0; i < accounts.size(); i++) {
            unSortedAccounts[i] = accounts.get(i);
        }

        return unSortedAccounts;
    }

    /*
    This method goes through each account thats in accounts ArrayList and calls the
    endOfMonth process on it.
    */
    public void endOfMonth() {
        for (int i = 0; i < accounts.size(); i++) {
            accounts.get(i).endOfMonth();
        }
    }
}