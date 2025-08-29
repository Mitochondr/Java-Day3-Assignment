package smartloan;

import java.util.List;

public class SmartLoanSystem {
    public static void main(String[] args) {

        List<LoanApplication> applications = List.of(
                new HomeLoan("Manisha", 4500000),
                new HomeLoan("Isiri", 6000000),
                new PersonalLoan("Shruthi", 300000),
                new PersonalLoan("Pranav", 700000)
        );


        LoanRegistry registry = new LoanRegistry();


        LoanProcessor processor = (LoanApplication app) -> {
            if (app.validateApplication()) {
                app.apply();
                if (app instanceof Approvable) {
                    ((Approvable) app).printDecision();
                }
            }
        };


        for (LoanApplication app : applications) {
            try {
                processor.process(app);
                registry.addApplication(app);
            } catch (LoanException e) {
                System.out.println("Error processing application for " + app.customerName + ": " + e.getMessage());
            }
        }


        System.out.println("\nAuditLog Methods");
        AuditLogger.logAnnotatedMethods(HomeLoan.class);
        AuditLogger.logAnnotatedMethods(PersonalLoan.class);


        System.out.println("\nHome Loan Applications");
        registry.printApplicationsByType(LoanType.HOME);

        System.out.println("\n Personal Loan Applications");
        registry.printApplicationsByType(LoanType.PERSONAL);
    }
}