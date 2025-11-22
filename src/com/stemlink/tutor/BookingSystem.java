package com.stemlink.tutor;

import com.stemlink.tutor.model.Student;
import com.stemlink.tutor.model.Mentor;
import com.stemlink.tutor.model.Subject;
import com.stemlink.tutor.model.Booking;
import com.stemlink.tutor.util.BookingValidator;
import com.stemlink.tutor.util.FeeCalculator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private static final List<Student> students = new ArrayList<>();
    private static final List<Mentor> mentors = new ArrayList<>();
    private static final List<Subject> subjects = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();

    private static double totalRevenue = 0.0;
    private static int totalBookingDuration = 0;

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   STEM Link Tutor Booking System     ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        initializeSubjects();

        registerUsers();


        createBookings();

        displayStatistics();
    }

    private static void initializeSubjects() {
        System.out.println("📚 Initializing subjects...");
        subjects.add(new Subject("JAVA-01", "Core Java OOP", 40, "PROGRAMMING"));
        subjects.add(new Subject("SPR-01", "Spring Boot Basics", 32, "PROGRAMMING"));
        subjects.add(new Subject("DB-01", "Database Design", 24, "DATABASE"));
        subjects.add(new Subject("REACT-01", "React Fundamentals", 36, "WEB"));
        subjects.add(new Subject("DSA-01", "Data Structures", 48, "PROGRAMMING"));
    }

    private static void registerUsers() {
        System.out.println("\n👥 Registering users...");

        Student s1 = new Student("Thor Odin-son", "thor@email.com");
        students.add(s1);

        Student s2 = new Student("Steve Rogers", "cap@email.com");
        students.add(s2);

        Student s3 = new Student("Bruce Banner", "hulk@email.com");
        students.add(s3);

        Mentor m1 = new Mentor("Dr. Doom", "Java", 2000.0, 4.8);
        mentors.add(m1);

        Mentor m2 = new Mentor("Prof. Tony Stark", "Spring Boot", 2500.0, 4.9);
        mentors.add(m2);

        Mentor m3 = new Mentor("Ms. Natasha Romanoff", "React", 1800.0, 4.7);
        mentors.add(m3);
    }

    private static void createBookings() {
        System.out.println("\n📅 Creating bookings...");

        attemptBooking(
                students.get(0).getStudentId(),
                mentors.get(0).getMentorId(),
                subjects.get(0).getTitle(),
                LocalDateTime.of(2025, 11, 20, 14, 0),
                2
        );

        attemptBooking(
                students.get(1).getStudentId(),
                mentors.get(1).getMentorId(),
                subjects.get(1).getTitle(),
                LocalDateTime.of(2025, 11, 18, 10, 0),
                3
        );

        attemptBooking(
                students.get(0).getStudentId(),
                mentors.get(2).getMentorId(),
                subjects.get(3).getTitle(),
                LocalDateTime.of(2025, 11, 15, 16, 0),
                5
        );

        attemptBooking(
                students.get(2).getStudentId(),
                mentors.get(2).getMentorId(),
                subjects.get(3).getTitle(),
                LocalDateTime.of(2025, 11, 21, 9, 30),
                1
        );

        attemptBooking(
                students.get(1).getStudentId(),
                mentors.get(0).getMentorId(),
                subjects.get(4).getTitle(),
                LocalDateTime.of(2025, 11, 22, 11, 0),
                2
        );
    }

    private static void displayStatistics() {
        System.out.println("\n📊 System Statistics");
        System.out.println("═══════════════════════════════════════");

        int totalStudents = students.size();
        int totalMentors = mentors.size();
        int totalSubjects = subjects.size();
        int totalBookings = bookings.size();

        double revenue = totalRevenue;
        double avgDuration = totalBookings == 0 ? 0.0 : (double) totalBookingDuration / totalBookings;

        System.out.println("  Total Students: " + totalStudents);
        System.out.println("  Total Mentors: " + totalMentors);
        System.out.println("  Total Subjects: " + totalSubjects);
        System.out.println("  Total Bookings: " + totalBookings);
        System.out.printf("  Total Revenue: LKR %.2f%n", revenue);
        System.out.printf("  Average Duration: %.1f hours%n", avgDuration);
    }

    private static void attemptBooking(
            String studentId,
            String mentorId,
            String subject,
            LocalDateTime scheduledTime,
            int duration
    ) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        System.out.println("\n  Attempting booking:");
        System.out.println("    Student: " + studentId);
        System.out.println("    Mentor: " + mentorId);
        System.out.println("    Subject: " + subject);
        System.out.println("    Time: " + scheduledTime.format(dtf));
        System.out.println("    Duration: " + duration + " hours");

        if (!BookingValidator.isValidBookingTime(scheduledTime)) {
            System.out.println("    ❌ Invalid booking time (must be in future)");
            return;
        }

        if (!BookingValidator.isValidDuration(duration)) {
            System.out.println("    ❌ Invalid duration (must be 1-4 hours)");
            return;
        }

        Booking booking = new Booking(studentId, mentorId, subject, scheduledTime, duration);
        bookings.add(booking);

        double baseFee = FeeCalculator.calculateBaseFee("STANDARD", duration);
        double platformFee = FeeCalculator.calculatePlatformFee(baseFee);
        double total = baseFee + platformFee;

        totalRevenue += total;
        totalBookingDuration += duration;

        System.out.println("    ✅ Booking created: " + booking.getBookingId());
        System.out.println("    💰 Fees - Base: LKR " + baseFee +
                " | Platform: LKR " + platformFee +
                " | Total: LKR " + total);
    }
}
