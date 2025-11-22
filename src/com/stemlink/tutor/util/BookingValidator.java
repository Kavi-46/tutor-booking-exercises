package com.stemlink.tutor.util;


import com.stemlink.tutor.constants.PlatformConstants;
import java.time.LocalDateTime;


public class BookingValidator {


    public static boolean isValidDuration(int hours) {
        return hours >= PlatformConstants.MIN_BOOKING_HOURS &&
                hours <= PlatformConstants.MAX_BOOKING_HOURS;
    }


    public static boolean isValidBookingTime(LocalDateTime time) {
        return time.isAfter(LocalDateTime.now());
    }
}