package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public final class SessionRequest {
    private final String studentId;
    private final String mentorId;
    private final String subject;

    private final String sessionNotes;
    private final List<String> materialsNeeded;
    private final boolean isUrgent;
    private final LocalDateTime preferredTime;
    private final int maxStudents;

    private SessionRequest(Builder builder) {
        this.studentId = builder.studentId;
        this.mentorId = builder.mentorId;
        this.subject = builder.subject;

        this.sessionNotes = builder.sessionNotes;
        this.materialsNeeded = new ArrayList<>(builder.materialsNeeded); // defensive copy
        this.isUrgent = builder.isUrgent;
        this.preferredTime = builder.preferredTime;
        this.maxStudents = builder.maxStudents;
    }

    public String getStudentId() { return studentId; }
    public String getMentorId() { return mentorId; }
    public String getSubject() { return subject; }
    public String getSessionNotes() { return sessionNotes; }
    public List<String> getMaterialsNeeded() { return new ArrayList<>(materialsNeeded); }
    public boolean isUrgent() { return isUrgent; }
    public LocalDateTime getPreferredTime() { return preferredTime; }
    public int getMaxStudents() { return maxStudents; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        String type = maxStudents > 1 ?
                "Group (max " + maxStudents + " students)" :
                "Individual";

        String notes = sessionNotes.isEmpty() ? "(none)" : sessionNotes;
        String materials = materialsNeeded.isEmpty() ? "(none)" : materialsNeeded.toString();
        String time = (preferredTime == null) ?
                "Not specified" :
                preferredTime.format(fmt);

        return "SessionRequest {\n" +
                "  Student: " + studentId + " | Mentor: " + mentorId + "\n" +
                "  Subject: " + subject + "\n" +
                "  Type: " + type + " | Urgent: " + (isUrgent ? "Yes" : "No") + "\n" +
                "  Notes: " + notes + "\n" +
                "  Materials: " + materials + "\n" +
                "  Preferred Time: " + time + "\n" +
                "}";
    }

    public static class Builder {

        // Required final fields
        private final String studentId;
        private final String mentorId;
        private final String subject;

        private String sessionNotes = "";
        private List<String> materialsNeeded = new ArrayList<>();
        private boolean isUrgent = false;
        private LocalDateTime preferredTime = null;
        private int maxStudents = 1;

        public Builder(String studentId, String mentorId, String subject) {
            this.studentId = studentId;
            this.mentorId = mentorId;
            this.subject = subject;
        }


        public Builder sessionNotes(String notes) {
            this.sessionNotes = notes;
            return this;
        }

        public Builder materialsNeeded(List<String> materials) {
            this.materialsNeeded = new ArrayList<>(materials); // defensive copy
            return this;
        }

        public Builder isUrgent(boolean urgent) {
            this.isUrgent = urgent;
            return this;
        }

        public Builder preferredTime(LocalDateTime time) {
            this.preferredTime = time;
            return this;
        }

        public Builder maxStudents(int count) {
            this.maxStudents = count;
            return this;
        }

        public SessionRequest build() {

            // Required field validation
            if (subject == null || subject.isEmpty()) {
                throw new IllegalArgumentException("Subject cannot be empty");
            }

            // Group session validation
            if (maxStudents > 1 && maxStudents < 2) {
                throw new IllegalArgumentException("Group sessions must allow at least 2 students");
            }

            // Urgent validation: cannot schedule more than 7 days ahead
            if (isUrgent && preferredTime != null) {
                LocalDateTime limit = LocalDateTime.now().plusDays(7);
                if (preferredTime.isAfter(limit)) {
                    throw new IllegalArgumentException(
                            "Urgent sessions cannot be scheduled more than 7 days in advance");
                }
            }

            return new SessionRequest(this);
        }
    }
}
