package smartloan;

class PersonalLoan extends LoanApplication implements Approvable {
    public PersonalLoan(String customerName, double amount) {
        super(customerName, amount, LoanType.PERSONAL);
    }

    @Override
    public boolean validateApplication() throws LoanException {
        if (amount <= 0) throw new LoanException("Invalid loan amount.");
        return true;
    }

    @Override
    @AuditLog
    public LoanStatus evaluateRisk() {
        status = (amount > 500000) ? LoanStatus.REJECTED : LoanStatus.APPROVED;
        return status;
    }
}