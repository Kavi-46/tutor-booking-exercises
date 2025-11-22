package com.stemlink.tutor.model;

public enum BookingStatus {
    PENDING,
    CONFIRMED,
    CANCELLED,
    COMPLETED;

    public boolean canTransitionTo(BookingStatus newStatus) {
        if (this == PENDING) {
            return newStatus == CONFIRMED || newStatus == CANCELLED;
        } else if (this == CONFIRMED) {
            return newStatus == COMPLETED || newStatus == CANCELLED;
        } else {
            return false;
        }
    }
}
