package com.stemlink.tutor.model;


import com.stemlink.tutor.util.IdGenerator;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Optional;

public final class Booking {
    private final String bookingId;
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final LocalDateTime scheduledTime;
    private final int duration;
    private BookingStatus status;
    private final LocalDateTime createdAt;


    public Booking(String studentId, String mentorId, String subject, LocalDateTime scheduledTime, int duration) {
        this.bookingId = IdGenerator.generateBookingId();
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject = subject;
        this.scheduledTime = scheduledTime;
        this.duration = duration;
        this.status = BookingStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }


    public String getBookingId() { return bookingId; }
    public String getStudentId() { return studentId; }
    public String getMentorId() { return mentorId; }
    public String getSubject() { return subject; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public int getDuration() { return duration; }
    public BookingStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public boolean updateStatus(BookingStatus newStatus) {
        if (newStatus == null) return false;
        if (this.status.canTransitionTo(newStatus)) {
            this.status = newStatus;
            return true;
        }
        return false;
    }
}