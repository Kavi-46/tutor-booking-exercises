package com.stemlink.tutor.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MentorSchedule {

    private final String mentorId;
    private final List<Slot> slots = new ArrayList<>();

    public MentorSchedule(String mentorId) {
        this.mentorId = mentorId;
    }

    public String getMentorId() {
        return mentorId;
    }

    public void addAvailability(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null || !start.isBefore(end)) {
            throw new IllegalArgumentException("Invalid slot times");
        }
        slots.add(new Slot(start, end));
    }

    public boolean isAvailable(LocalDateTime start, int durationHours) {
        LocalDateTime end = start.plusHours(durationHours);
        for (Slot s : slots) {
            if (!s.overlaps(start, end)) {
                continue;
            }
            if (!start.isBefore(s.start) && !end.isAfter(s.end)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasConflict(LocalDateTime start, LocalDateTime end, List<MentorSchedule> schedules) {
        if (schedules == null || schedules.isEmpty()) return false;
        for (MentorSchedule ms : schedules) {
            for (Slot s : ms.slots) {
                if (s.overlaps(start, end)) return true;
            }
        }
        return false;
    }

    private static class Slot {
        private final LocalDateTime start;
        private final LocalDateTime end;

        public Slot(LocalDateTime start, LocalDateTime end) {
            this.start = start;
            this.end = end;
        }

        public boolean overlaps(LocalDateTime s2, LocalDateTime e2) {
            return start.isBefore(e2) && s2.isBefore(end);
        }
    }
}
