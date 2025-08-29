package smartloan;

abstract class LoanApplication {
    private static int counter = 1000;
    protected int applicationId;
    protected String customerName;
    protected double amount;
    protected LoanType type;
    protected LoanStatus status;

    static {
        System.out.println("SmartLoan System initialized.");
    }

    public LoanApplication(String customerName, double amount, LoanType type) {
        this.applicationId = counter++;
        this.customerName = customerName;
        this.amount = amount;
        this.type = type;
        this.status = LoanStatus.PENDING;
    }

    public void apply() {
        this.status = LoanStatus.PENDING;
    }

    public abstract boolean validateApplication() throws LoanException;

    @Override
    public String toString() {
        return String.format("ID: %d     Name: %s        Amount: ₹%.2f      Type: %s         Status: %s",
                applicationId, customerName, amount, type, status);
    }

    public LoanStatus getStatus() {
        return status;
    }

    public LoanType getType() {
        return type;
    }
}