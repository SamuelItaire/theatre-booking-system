package com.example.caexercise1;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class BookingTest {

    @Test
    void getBookingId() {
        // Create mock Customer and Performance objects for testing
        Customer customer = new Customer("John Doe", "john@example.com", "1234567890");
        Performance performance = new Performance(new Show("Show Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70), LocalDate.of(2024, 1, 1), "Matinee"); // Pass "Matinee"

        // Create Booking object
        Booking booking = new Booking(customer, performance, Arrays.asList("A1", "A2"));

        // Test if the booking ID is assigned correctly
        assertEquals(1, booking.getBookingId(), "Booking ID should be 1 for the first booking");
    }

    @Test
    void getCustomer() {
        // Create mock Customer and Performance objects for testing
        Customer customer = new Customer("John Doe", "john@example.com", "1234567890");
        Performance performance = new Performance(new Show("Show Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70), LocalDate.of(2024, 1, 1), "Matinee"); // Pass "Matinee"

        // Create Booking object
        Booking booking = new Booking(customer, performance, Arrays.asList("A1", "A2"));

        // Test if the customer is retrieved correctly
        assertEquals(customer, booking.getCustomer(), "Customer should be the same object as the one passed in");
    }

    @Test
    void getPerformance() {
        // Create mock Customer and Performance objects for testing
        Customer customer = new Customer("John Doe", "john@example.com", "1234567890");
        Performance performance = new Performance(new Show("Show Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70), LocalDate.of(2024, 1, 1), "Matinee"); // Pass "Matinee"

        // Create Booking object
        Booking booking = new Booking(customer, performance, Arrays.asList("A1", "A2"));

        // Test if the performance is retrieved correctly
        assertEquals(performance, booking.getPerformance(), "Performance should be the same object as the one passed in");
    }

    @Test
    void getSeats() {
        // Create mock Customer and Performance objects for testing
        Customer customer = new Customer("John Doe", "john@example.com", "1234567890");
        Performance performance = new Performance(new Show("Show Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70), LocalDate.of(2024, 1, 1), "Matinee"); // Pass "Matinee"

        // Create Booking object
        Booking booking = new Booking(customer, performance, Arrays.asList("A1", "A2"));

        // Test if the seats are retrieved correctly
        assertEquals(Arrays.asList("A1", "A2"), booking.getSeats(), "Seats should be 'A1' and 'A2'");
    }


}
