package smartloan;

class HomeLoan extends LoanApplication implements Approvable {

    public HomeLoan(String customerName, double amount){
        super(customerName, amount, LoanType.HOME);
    }
    @Override
    public boolean validateApplication() throws LoanException {
        if(amount<= 0) throw new LoanException("Invalid amount");
        return true;
    }

    @Override
    @AuditLog
    public LoanStatus evaluateRisk(){
        status = (amount < 5000000) ? LoanStatus.APPROVED : LoanStatus.REJECTED;
        return status;
    }

}

