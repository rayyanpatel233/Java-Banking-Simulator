public class Transaction { // This line defines the Transaction class.
    /*
    This creates the instance variables needed for this program.
    */
    private String type;
    private double amount;

    /*
    This method defines the constructor for the Transaction calls, it sets the amount and type. 
    */
    public Transaction(String type, double amount) {
        this.amount = amount;
        this.type = type;
    }

    /*
    This method overrides the toString method from the big o object class,
    so I can print out the transaction easily and so it looks good.
    */
    @Override
    public String toString() {
        return type + ": " + String.format("%.2f", amount);
    }
}