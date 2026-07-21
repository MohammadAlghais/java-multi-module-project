package com.mycompany.fleetandaircraftmanagement;

import java.io.Serializable;

public class Booking implements Serializable {

    private String bookingId;
    private String passengerName;
    private String flightId;
    private String seatNumber;
    private String ticketClass;
    private String status;

    public Booking(String bookingId, String passengerName, String flightId, String seatNumber, String ticketClass, String status)  {

        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.flightId = flightId;
        this.seatNumber = seatNumber;
        this.ticketClass = ticketClass;
        this.status = status;
    }

    
    
    
    public String getBookingId() {
        return bookingId;
    }
  public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    
  
  
    
    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }
    
    
    

    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    
    
    
    
    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    
    
    public String getTicketClass() {
        return ticketClass;
    }

    public void setTicketClass(String ticketClass) {
        this.ticketClass = ticketClass;
    }
    
    
    

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
    
    
    @Override
    public String toString() {
        return bookingId + " " + passengerName + " " + flightId + " "
                + seatNumber + " " + ticketClass + " " + status;
    }
} 