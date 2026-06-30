public class FinancialForecast {

    // Recursive method to calculate future value
    public static double futureValue(double amount, double growthRate, int years) {

        // Base case
        if (years == 0) {
            return amount;
        }

        // Recursive call
        return futureValue(amount, growthRate, years - 1) * (1 + growthRate);

    }

    public static void main(String[] args) {

        double currentAmount = 10000;
        double growthRate = 0.10;   //10%
        int years = 5;

        double future = futureValue(currentAmount, growthRate, years);

        System.out.println("Current Amount : ₹" + currentAmount);
        System.out.println("Growth Rate : " + (growthRate * 100) + "%");
        System.out.println("Years : " + years);
        System.out.println("Future Value : ₹" + future);

    }

}