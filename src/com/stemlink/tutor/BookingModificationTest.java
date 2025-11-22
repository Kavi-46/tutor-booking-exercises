package com.stemlink.tutor;

import java.time.LocalDateTime;

public class BookingModificationTest {
    public static void main(String[] args) {

        Booking b = new Booking(
                "STU-009",
                "MEN-011",
                "Algorithms",
                LocalDateTime.now().plusDays(1), 2);

        Booking modified = new Booking(
                b.getStudentId(),
                b.getMentorId(),
                b.getSubject(),
                b.getScheduledTime().plusDays(2), 3);
    }
}

