package com.example.caexercise1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

class PerformanceTest {

    private Performance performance;
    private Show show;

    @BeforeEach
    void setUp() {
        // Create a Show object to pass to the Performance constructor
        show = new Show("Show Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        // Convert the string "2024-01-01" to a LocalDate
        LocalDate date = LocalDate.parse("2024-01-01");
        // Create a Performance object (with LocalDate for the date)
        performance = new Performance(show, date, "Matinee");
    }

    @Test
    void getShow() {
        assertNotNull(performance.getShow(), "The show should not be null.");
        assertEquals("Show Title", performance.getShow().getTitle(), "The show title should match.");
    }

    @Test
    void getDate() {
        // We now expect a LocalDate, so we compare it accordingly
        assertEquals(LocalDate.parse("2024-01-01"), performance.getDate(), "The performance date should match.");
    }

    @Test
    void getTime() {
        assertEquals("Matinee", performance.getTime(), "The performance time should match.");
    }


}
