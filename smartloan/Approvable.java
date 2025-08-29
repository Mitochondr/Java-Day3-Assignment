package smartloan;

interface Approvable {
    @AuditLog
    LoanStatus evaluateRisk();

    default void printDecision(){
        System.out.println("Final Decision: " + evaluateRisk());
    }


}
