public class LoanDecision {

    public static String evaluate(
            int age,
            double income,
            int creditScore,
            char employment
    ) {

        // Validate input
        if (age < 18 || age > 65)
            return "Invalid Input";

        if (income < 5.0 || income > 500.0)
            return "Invalid Input";

        if (creditScore < 300 || creditScore > 850)
            return "Invalid Input";

        if (employment != 'C' && employment != 'F')
            return "Invalid Input";

        // Determine risk
        String risk;

        if (creditScore <= 500)
            risk = "High";
        else if (creditScore <= 700)
            risk = "Medium";
        else
            risk = "Low";

        // Business rules
        if (risk.equals("High")) {
            return "REJECT";
        }

        if (income < 15.0) {

            if (employment == 'C' && risk.equals("Low")) {
                return "MANUAL REVIEW";
            }

            return "REJECT";
        }

        // income >= 15
        if (employment == 'C') {
            return "APPROVE";
        }

        return "MANUAL REVIEW";
    }
}