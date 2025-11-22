package com.stemlink.tutor.util;


import com.stemlink.tutor.constants.PlatformConstants;


public class FeeCalculator {


    public static double calculateBaseFee(String type, int hours) {
        return PlatformConstants.STANDARD_HOURLY_RATE * hours;
    }


    public static double calculatePlatformFee(double baseAmount) {
        return baseAmount * PlatformConstants.PLATFORM_FEE_PERCENTAGE;
    }
}