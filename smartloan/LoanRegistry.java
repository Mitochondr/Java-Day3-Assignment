package smartloan;

import java.util.*;

class LoanRegistry {
    private Map<LoanType, List<LoanApplication>> registry = new HashMap<>();

    public void addApplication(LoanApplication app) {
        registry.computeIfAbsent(app.getType(), k -> new ArrayList<>()).add(app);
    }

    public <T extends LoanApplication> void printApplicationsByType(LoanType type) {
        List<T> apps = (List<T>) registry.getOrDefault(type, Collections.emptyList());
        apps.forEach(System.out::println);
    }
}