package com.example.caexercise1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    private Customer customer;

    @BeforeEach
    void setUp() {
        // Assuming Customer constructor takes name, email, and phone
        customer = new Customer("John Doe", "john.doe@example.com", "1234567890");
    }

    @Test
    void getName() {
        // Test if the name is returned correctly
        assertEquals("John Doe", customer.getName(), "The name should be John Doe.");
    }

    @Test
    void getEmail() {
        // Test if the email is returned correctly
        assertEquals("john.doe@example.com", customer.getEmail(), "The email should be john.doe@example.com.");
    }

    @Test
    void getPhone() {
        // Test if the phone number is returned correctly
        assertEquals("1234567890", customer.getPhone(), "The phone number should be 1234567890.");
    }

    @Test
    void testToString() {
        // Updated expected string to match the actual output format
        String expectedString = "Customer{Name='John Doe', Email='john.doe@example.com', Phone='1234567890'}";
        assertEquals(expectedString, customer.toString(), "The toString() method should return the correct string representation.");
    }

}
