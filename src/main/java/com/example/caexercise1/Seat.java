package com.example.caexercise1;

public class Seat {
    private String seatNumber;  // Seat identifier (e.g., "A1", "B3")

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getSeatLabel() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    @Override
    public String toString() {
        return seatNumber;  // This will return the seat number when Seat is printed
    }
}
