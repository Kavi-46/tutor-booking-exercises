package com.stemlink.tutor.util;

import com.stemlink.tutor.util.FeeCalculator;

public class DiscountCalculator {

    public static final double FIRST_TIME_DISCOUNT = 0.20;
    public static final double BULK_DISCOUNT = 0.10;
    public static final double LOYALTY_DISCOUNT = 0.05;
    public static final int LOYALTY_THRESHOLD = 5;

    private DiscountCalculator() {}

    public static double calculateDiscountedBaseFee(double baseFee, boolean isFirstTime, int durationHours, int previousBookingsCount) {
        double discounted = baseFee;

        if (isFirstTime) {
            discounted = discounted * (1 - FIRST_TIME_DISCOUNT);
        }

        if (durationHours >= 3) {
            discounted = discounted * (1 - BULK_DISCOUNT);
        }

        if (previousBookingsCount >= LOYALTY_THRESHOLD) {
            discounted = discounted * (1 - LOYALTY_DISCOUNT);
        }

        return discounted;
    }
}
