package com.example.caexercise1;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ShowTest {

    @Test
    void getPerformances() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        assertNotNull(show.getPerformances(), "Performances should not be null");
        assertTrue(show.getPerformances().isEmpty(), "Performances should be empty initially");
    }

    @Test
    void getTitle() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        assertEquals("Title", show.getTitle(), "Title should be 'Title'");
    }

    @Test
    void setTitle() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        show.setTitle("New Title");
        assertEquals("New Title", show.getTitle(), "Title should be updated to 'New Title'");
    }

    @Test
    void getRunningTime() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        assertEquals(120, show.getRunningTime(), "Running time should be 120 minutes");
    }

    @Test
    void setRunningTime() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        show.setRunningTime(150);
        assertEquals(150, show.getRunningTime(), "Running time should be updated to 150 minutes");
    }

    @Test
    void getStartDate() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        assertEquals("2024-01-01", show.getStartDate(), "Start date should be '2024-01-01'");
    }

    @Test
    void setStartDate() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        show.setStartDate("2024-02-01");
        assertEquals("2024-02-01", show.getStartDate(), "Start date should be updated to '2024-02-01'");
    }

    @Test
    void getEndDate() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        assertEquals("2024-01-15", show.getEndDate(), "End date should be '2024-01-15'");
    }

    @Test
    void setEndDate() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        show.setEndDate("2024-02-15");
        assertEquals("2024-02-15", show.getEndDate(), "End date should be updated to '2024-02-15'");
    }

    @Test
    void getStallPrice() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        assertEquals(50, show.getStallPrice(), "Stall price should be 50");
    }

    @Test
    void setStallPrice() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        show.setStallPrice(60);
        assertEquals(60, show.getStallPrice(), "Stall price should be updated to 60");
    }

    @Test
    void getCirclePrice() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        assertEquals(60, show.getCirclePrice(), "Circle price should be 60");
    }

    @Test
    void setCirclePrice() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        show.setCirclePrice(65);
        assertEquals(65, show.getCirclePrice(), "Circle price should be updated to 65");
    }

    @Test
    void getBalconyPrice() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        assertEquals(70, show.getBalconyPrice(), "Balcony price should be 70");
    }

    @Test
    void setBalconyPrice() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        show.setBalconyPrice(80);
        assertEquals(80, show.getBalconyPrice(), "Balcony price should be updated to 80");
    }

    @Test
    void testToString() {
        Show show = new Show("Title", 120, "2024-01-01", "2024-01-15", 50, 60, 70);
        String expected = "Show{title='Title', runningTime=120, startDate='2024-01-01', endDate='2024-01-15', stallPrice=50, circlePrice=60, balconyPrice=70}";
        assertEquals(expected, show.toString(), "toString should return the correct string representation");
    }


}
