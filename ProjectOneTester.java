/*
This program is designed to simulate a bank. This program allows the user to simulate basic things that they would do 
at a bank. For exmaple this program allows the user to open accounts (chequing or savings account), close accounts which
they do not need anymore, sort their account by highest to lowest balance so they can see which accounts has the most
money, they can deposit money, they can withdraw money, they can transfer money between accounts, they can get a 
transaction history for any account, this program will also do end of month process like apply interets and fees,
and also the user can exit. One thing to note is that different accounts do slightly different things as well as
have different restrictions. This program consists of 5 classes not including the tester. The Account class has
all the methods for basic functionality of what each accoutn should have/implement like depsoit and more. This 
class also overrides methods like toString, compareTo, and equals. The account class is like a maneger for the
what different types of accounts should do. The Bank class is like a manger for all accounts. It allows you to open
accounts, close accounts, sort accounts, find accounts, and also perform end of month process for all accounts. The
ChequingAccount class is a type of Account, It extends Account so it can perform basic functionality like deposit and
more. It should also override the withdraw method so overdraft can be implemented also it should override end of month
process since it has fees depending on balance, and if overdrft has been used and not payed back. The SavingAccount class
is a type of Account, It extends Account so it can perform basic functionality like deposit and more. It should override
withdraw method so I can limit the number of transactions also it should override end of month process so fees and 
interest can be applied as needed. The Transaction class allows me to transaction objects which have instance variables
like type and amount so I can store each transaction with some discription and it should also ooverride toString so 
transaction can be printed proeprly with all the information needed. The last and final class in the ProjectOneTester
which combines and tests each of the classes and their functionality so I can simulate a actual bank.
*/

import java.util.Scanner; // Imports a scanner so it can be used to gte input.

public class ProjectOneTester { // This line defines the ProjectOneTester class.
    public static void main(String[] args) {
        /*
        This creates the instance variables needed for this program.
        */
        int choice = 0;
        double amount = 0;
        String accountNumber;
        Bank b1 = new Bank();
        Account a1, a2;
        Account[] a1Sorted, a1unSortedAccounts;

        Scanner input = new Scanner(System.in); // Creates the scanner object.

        /*
        The next two lines print the welcome message. 
        */
        System.out.println("\nWelcome to bank simulator!");
        System.out.println("\nWhat would you like to do today?\n");

        while (choice != 8) { // The while loop runs until the user enters 8.
            /*
            The next few lines print the options for the user to choose form. 
            */
            System.out.println("Menu options are:\n");
            System.out.println("1. Would you like to open an account?");
            System.out.println("2. Would you like to close an account?");
            System.out.println("3. Would you like to sort your accounts by balance?");
            System.out.println("4. Would you like to deposit money?");
            System.out.println("5. Would you like to withdraw money?");
            System.out.println("6. Would you like to transfer money between accounts?");
            System.out.println("7. Would you like to get your statement?");
            System.out.println("8. Would you like to exit?\n");

            /*
            The next 4 lines asks the user to choose an option, sets the answer to choice,
            clears the buffer, and prints a new line. 
            */
            System.out.print("Enter a number from 1 to 8: ");
            choice = input.nextInt();
            input.nextLine();
            System.out.println();

            if (choice == 1) { // If the user entered one do the following.
                /*
                The next 3 lines prints out the options for opening an account. 
                */
                System.out.println("1. Would you like to open a savings account (Interest rate: 1%; Withdrawal limit: 5; Withdrawal limit fee if exceeded: $5)?");
                System.out.println("2. Would you like to open a chequing account (Minimum balance required: 3000; Below minimum fee: $5; Overdraft limit: $300; Overdraft fee if not paid back: $5)?");
                System.out.println("3. Would you like to go back to the menu?\n");

                /*
                The next 4 lines ask the user to choose an option, sets the answer to choice,
                clears the buffer, and prints a new line. 
                */
                System.out.print("Enter a number from 1 to 3: ");
                choice = input.nextInt();
                input.nextLine();
                System.out.println();

                /*
                The next few lines checks if the choice was 1 or 2, if it was it asks the user to enter an initial balance
                and if they dont they should enter 0. Then the answer gets set to amount, then clear the buffer, and print
                a new line. 
                */
                if (choice == 1 || choice == 2) {
                    System.out.print("Enter an initial balance to deposit if you have without the $ sign (If you dont enter 0): ");
                    amount = input.nextDouble();
                    input.nextLine();
                    System.out.println();
                }

                /*
                The next few lines checks if the amount is invalid, if it is it prints and error message, and sets amount to 0. 
                */
                if (amount <= 0) {
                    System.out.println("Next time enter a valid amount, initial balance will be $0.\n");
                    amount = 0;
                }

                /*
                If the choice was 1 then the porgram opens a savings account, if it returns true then tells the user the 
                account has been opened, and shows the user their account number.  
                */
                if (choice == 1) {
                    if (b1.openAccount("Saving Account", amount)) {
                        System.out.println("Your savings account has been opened.\n");
                        System.out.println("Your account number is " + b1.getAccountNumber() + " (DONT FORGET YOUR ACCOUNT NUMBER!)\n");
                    }
                }

                /*
                If the choice was 2 then the porgram opens a chequing account, if it returns true then tells the user the 
                account has been opened, and shows the user their account number.
                */
                else if (choice == 2) {
                    if (b1.openAccount("Chequing Account", amount)) {
                        System.out.println("Your chequing account has been opened.\n");
                        System.out.println("Your account number is " + b1.getAccountNumber() + " (DONT FORGET YOUR ACCOUNT NUMBER!)\n");
                    }
                }

                /*
                If the choice was 3 do nothing and go back to the main menu. 
                */
                else if (choice == 3) {

                }

                /* 
                If the user entered any other number the program prints out an error message, sets teh choice to 0,
                and goes back to the main menu.
                */
                else {
                    System.out.println("PLEASE ENTER A VALID CHOICE NEXT TIME!\n");
                    choice = 0;
                }
            }

            /* 
            If the user entered 2 then the program asks the user for their account number, stores it into accountNumber,
            prints a new line, attemps to close that account, and if it returned true the porgram prints out a message
            telling the user it has been closed and if it returned false then the program tells the user they to enter
            a valid account number next time and returns to the main menu.
            */
            else if (choice == 2) {
                System.out.print("What is your account number? ");
                accountNumber = input.nextLine();
                System.out.println();

                if (b1.closeAccount(accountNumber)) {
                    System.out.println("Your account has been closed.\n");
                }
                else {
                    System.out.println("PLEASE ENTER A VALID ACCOUNT NUMBER NEXT TIME!\n");
                }
            }

            /* 
            If the the user entered 3 a1Sorted gets sets an array with the accounts sorted by balance, then the program 
            prints all of the accounts in order from highest to lowest balance with account type, account number, and 
            the balance.
            */
            else if (choice == 3) {
                a1Sorted = b1.sortAccount();

                for (Account i : a1Sorted) {
                    System.out.println("Account Type: " + i.getType());
                    System.out.println("Account Number: " + i.getAccountNumber());
                    System.out.println("Balance: $" + String.format("%.2f", i.getBalance()) + "\n");
                }

                if (a1Sorted.length == 0) {
                    System.out.println("No accounts available!\n");
                }
            }

            /* 
            If the user entered 4 then the program asks the user to enter the amount they would like to deposit, that gets 
            sets to amount, clear the buffer, and prints a new line. After that the program asks the user what is the 
            account number they would like to deposit to, stores that in accountNumber, and prints a new line. After that
            teh program finds the account and stores the object into a1. Then the program checks if a1 is not null and
            if it is not then the program attemps to deposit the money, if it returns true then the programs tells the 
            user the deposit was successful and prints their new balacne, if it returned false then the program tells the
            user to enter a valid amount next time. Also if a1 is null then the program tells the user to enter a valid 
            account number next time and the program goes back to the main menu. 
            */
            else if (choice == 4) {
                System.out.print("Enter the amount you would like to deposit without the $ sign? ");
                amount = input.nextDouble();
                input.nextLine();
                System.out.println();

                System.out.print("What is your account number for the account you would like to deposit to? ");
                accountNumber = input.nextLine();
                System.out.println();

                a1 = b1.findAccount(accountNumber);

                if (a1 != null) {
                    if (a1.deposit(amount)) {
                        System.out.println("The transaction was successful.\n");
                        System.out.println("Your new balance is:\n");
                        System.out.println(a1 + "\n");
                    }
                    else {
                        System.out.println("ENTER A VALID AMOUNT NEXT TIME!\n");
                    }
                }
                else {
                    System.out.println("ENTER A VALID ACCOUNT NUMBER NEXT TIME!\n");
                }
            }

            /*
            If the user entered 5 then the program asks the user to enter the amount they would like to withdraw, that gets 
            sets to amount, clear the buffer, and prints a new line. After that the program asks the user what is the 
            account number they would like to withdraw to, stores that in accountNumber, and prints a new line. After that
            the program finds the account and stores the object into a1. Then the program checks if a1 is not null and
            if it is not then the program attemps to withdraw the money, if it returns true then the programs tells the 
            user the withdraw was successful and prints their new balacne, if it returned false then the program tells the
            user to enter a valid amount next time. Also if a1 is null then the program tells the user to enter a valid 
            account number next time and the program goes back to the main menu.
            */
            else if (choice == 5) {
                System.out.print("Enter the amount you would like to withdraw without the $ sign? ");
                amount = input.nextDouble();
                input.nextLine();
                System.out.println();

                System.out.print("What is your account number for the account you would like to withdraw from? ");
                accountNumber = input.nextLine();
                System.out.println();

                a1 = b1.findAccount(accountNumber);

                if (a1 != null) {
                    if (a1.withdraw(amount)) {
                        System.out.println("The transaction was successful.\n");
                        System.out.println("Your new balance is:\n");
                        System.out.println(a1 + "\n");
                    }
                    else {
                        System.out.println("ENTER A VALID AMOUNT NEXT TIME!\n");
                    }
                }
                else {
                    System.out.println("ENTER A VALID ACCOUNT NUMBER NEXT TIME!\n");
                }
            }

            /*
            If the user entered 6 then the program asks the user the amount they would like to transfer, then that gets
            stored into amount, the buffer is cleared, and a new line is printed. After that the program asks the user
            the account number they would like to withdraw from, stores that into accountNumber, and prints a new line.
            After that the program finds the accoutn object using the account number and stores it into a1. After that 
            the program asks the user the account number they would like to deposit to, stores that into 
            accountNumber, and prints a new line. After that the program finds the accoutn object using the account 
            number and stores it into a2. Then the program checks if a1 or a2 are null and if they are it prints out
            the corresponding error message. Then the program checks if a1 and s2 are not null and if they are not 
            the program transfers teh amount, if it returns true then the program tells the user it was successful,
            and prints out the accounts. If the transfer returned false then the program tells the user to enter
            a valid amount next time and goes back to the main menu. Also if a1 or a2 were null then the program does
            not attempt the transfer.
            */
            else if (choice == 6) {
                System.out.print("Enter the amount you would like to transfer without the $ sign? ");
                amount = input.nextDouble();
                input.nextLine();
                System.out.println();

                System.out.print("What is your account number for the account you would like to withdraw from? ");
                accountNumber = input.nextLine();
                System.out.println();

                a1 = b1.findAccount(accountNumber);

                System.out.print("What is your account number for the account you would like to deposit to? ");
                accountNumber = input.nextLine();
                System.out.println();

                a2 = b1.findAccount(accountNumber);

                if (a1 == null) {
                    System.out.println("ENTER A VALID ACCOUNT NUMBER FOR THE FIRST ACCOUNT NEXT TIME!\n");
                }
                
                if (a2 == null) {
                    System.out.println("ENTER A VALID ACCOUNT NUMBER FOR THE SECOND ACCOUNT NEXT TIME!\n");
                }
                
                if (a1 != null && a2 != null) {
                    if (a1.transfer(amount, a2)) {
                        System.out.println("The transaction was successful.\n");
                        System.out.println("Your new balance is:\n");
                        System.out.println(a1 + "\n");
                        System.out.println(a2 + "\n");
                    }
                    else {
                        System.out.println("ENTER A VALID AMOUNT NEXT TIME!\n");
                    }
                }
            }

            /* 
            If the user entered 7 then the program asks the user the account number they would like to get the
            statement for, stores that into accountNumber, and prints a new line. Then the programs finds the 
            account and stores the object into a1. If a1 is null then the program prints out an error message,
            if a1 is not null then the program attemps to calll the statement method, if it returns false then
            the program tells the user no transactions have been made and if the getStatement retuned true then
            the transaction history gets printed.
            */
            else if (choice == 7) {
                System.out.print("What is your account number you would like to get the statement for? ");
                accountNumber = input.nextLine();
                System.out.println();

                a1 = b1.findAccount(accountNumber);

                if (a1 != null) {
                    if (a1.getStatement() == false) {
                        System.out.println("No transactions yet.\n");
                    }
                    System.out.println();
                }
                else {
                    System.out.println("ENTER A VALID ACCOUNT NUMBER NEXT TIME!\n");
                }
            }

            /* 
            If the user entered 8 then the program asks the user if they want to see their accounts again after the
            end of month process or if they just want to exit. If the user enters 1 that gets stored into choice, the
            buffer is cleared, and a new line is printed. If the choice is 1 then the program runs the end of month
            process, stores all the accounts in a1unSortedAccounts, and prints each account. Then the program prints
            a good bye message, and the input object is closed, sets choice to 8. If the user entered 2 then a good
            bye message gets printed, choice is set to 8, and input object is closed. If the user entered anything
            else besides 1 and 2 an error message gets printed and choice is set to 0. After choice 1 or 2 is ran
            the program ends.
            */
            else if (choice == 8) {
                System.out.println("1. Before you leave would you like to see your accounts again after the end of month process?");
                System.out.println("2. Would you still like to exit?\n");

                System.out.print("Enter a number from 1 to 2: ");
                choice = input.nextInt();
                input.nextLine();
                System.out.println();

                if (choice == 1) {
                    b1.endOfMonth();
                    a1unSortedAccounts = b1.unSortedAccount();

                    for (int i = 0; i < b1.getSize(); i++) {
                        a1 = b1.findAccount(a1unSortedAccounts[i].getAccountNumber());
                        System.out.println(a1 + "\n");
                    }

                    if (a1unSortedAccounts.length == 0) {
                        System.out.println("No accounts available!\n");
                    }

                    System.out.println("Good Bye!");
                    choice = 8;
                    input.close();
                }
                else if (choice == 2) {
                    System.out.println("Good Bye!");
                    choice = 8;
                    input.close();
                }
                else {
                    System.out.println("PLEASE ENTER A VALID CHOICE NEXT TIME!\n");
                    choice = 0;
                }
            }

            /* 
            If the user entered anything besides 1 to 8, then an error message gets printed and the
            program goes back to the main menu.
            */
            else {
                System.out.println("PLEASE ENTER A VALID CHOICE NEXT TIME!\n");
            }
        }
    }
}