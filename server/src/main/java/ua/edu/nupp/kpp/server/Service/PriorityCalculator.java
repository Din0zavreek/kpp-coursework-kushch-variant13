package ua.edu.nupp.kpp.server.Service;

import ua.edu.nupp.kpp.server.Models.Request;
import java.util.List;

public class PriorityCalculator {

    public static double calculate(double factor1, double factor2, double factor3) {
        if (Double.isNaN(factor1) || Double.isNaN(factor2) || Double.isNaN(factor3) ||
                Double.isInfinite(factor1) || Double.isInfinite(factor2) || Double.isInfinite(factor3)) {
            throw new IllegalArgumentException("Фактори не можуть бути NaN або нескінченністю");
        }
        if (factor1 < 0 || factor1 > 100 || factor2 < 0 || factor2 > 100 || factor3 < 0 || factor3 > 100) {
            throw new IllegalArgumentException("Кожен фактор має бути в діапазоні 0..100");
        }
        return Math.round((0.40 * factor1 + 0.35 * factor2 + 0.25 * factor3) * 100.0) / 100.0;
    }

    public double calculateOverallPriority(List<Request> requests) {
        if (requests == null || requests.isEmpty()) {
            return 0.0;
        }
        long unresolvedCount = requests.stream()
                .filter(r -> "НОВА".equalsIgnoreCase(r.getState()) || "В_РОБОТІ".equalsIgnoreCase(r.getState()))
                .count();
        return Math.round(((double) unresolvedCount / requests.size() * 100.0) * 100.0) / 100.0;
    }
}