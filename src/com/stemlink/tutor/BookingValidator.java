package com.stemlink.tutor;

import java.time.LocalDateTime;

public class BookingValidator {

    public BookingValidator() {}

    public static boolean isValidBookingTime(LocalDateTime bookingTime) {
        return bookingTime.isAfter(LocalDateTime.now());
    }

    public static boolean isValidDuration(int hours) {
        return hours >= 1 && hours <= 4;
    }

    public static boolean isSlotAvailable(
            LocalDateTime newStart,
            LocalDateTime newEnd,
            LocalDateTime existingStart,
            LocalDateTime existingEnd
    ) {
        boolean overlap = newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart);
        return !overlap;
    }
}
