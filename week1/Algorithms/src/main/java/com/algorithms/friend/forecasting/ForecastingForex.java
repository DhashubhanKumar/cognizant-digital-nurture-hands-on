package com.algorithms.friend.forecasting;

public class ForecastingForex {

    /**
     * Calculates future value using an iterative loop.
     * Time Complexity: O(n)
     * Space Complexity: O(1) auxiliary space (highly optimized compared to recursive stack space).
     */
    public double forecastIterative(double initialValue, double growthRate, int periods) {
        double result = initialValue;
        for (int i = 0; i < periods; i++) {
            result = result * (1 + growthRate);
        }
        return result;
    }

    /**
     * Tail recursive forecasting calculation.
     * Time Complexity: O(n)
     * Space Complexity: O(n) (or O(1) if optimized by the compiler via tail call optimization).
     */
    public double forecastTailRecursive(double currentValue, double growthRate, int periods) {
        if (periods <= 0) {
            return currentValue;
        }
        return forecastTailRecursive(currentValue * (1 + growthRate), growthRate, periods - 1);
    }
}
