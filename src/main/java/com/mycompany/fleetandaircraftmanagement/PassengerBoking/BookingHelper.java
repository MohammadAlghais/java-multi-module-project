package com.mycompany.fleetandaircraftmanagement;

import java.util.ArrayList;

public class BookingHelper {

    //  ArrayList to store all bookings
    private static ArrayList<Booking> bookingList = FileManager.readBookingFile();

    // ArrayList to store the available flights
    private static ArrayList<Flight> flightList = new ArrayList<>();

    // Fill in the data manually because there is no fourth module, so we do not want to leave it empty
    static {
        flightList.add(new Flight("F101", "Dubai","20/07/2026", "10:00 AM","Ahmed Ali" ));
        flightList.add(new Flight("F102", "London","25/07/2026", "12:00 PM","Omar Ahmed" ));
        flightList.add(new Flight("F105", "Japan","3/08/2026", "4:00 PM","Yousef khalid" ));
    }

    // Returns all bookings
    public static ArrayList<Booking> getBookingList() {
        return bookingList;
    }

    // Returns all available flights
    public static ArrayList<Flight> getFlightList() {
        return flightList;
    }

    // Adds a new booking
    public static boolean addBooking(Booking booking) {

        // Prevent duplicate booking ID
        if (searchBooking(booking.getBookingId()) != null) {
            return false;
        }

        bookingList.add(booking);
        FileManager.writeBookingFile(bookingList);
        return true;
        
    }

    // Searches for a booking by booking ID
    public static Booking searchBooking(String bookingId) {

        for (Booking booking : bookingList) {

            if (booking.getBookingId().equalsIgnoreCase(bookingId)) {
                return booking;
            }
        }

        return null;
    }

    // Updates an existing booking
    public static boolean editBooking(String bookingId,String passengerName,String flightId, String seatNumber,  String ticketClass,String status) {

        Booking booking = searchBooking(bookingId);

        if (booking == null) {
            return false;
        }

        booking.setPassengerName(passengerName);
        booking.setFlightId(flightId);
        booking.setSeatNumber(seatNumber);
        booking.setTicketClass(ticketClass);
        booking.setStatus(status);
        FileManager.writeBookingFile(bookingList);
        return true;
    }

    // Cancels a booking
    public static boolean cancelBooking(String bookingId) {

        Booking booking = searchBooking(bookingId);

        if (booking == null) {
            return false;
        }

        booking.setStatus("Cancelled");
        FileManager.writeBookingFile(bookingList);
        return true;
    }

    // Returns passengers booked on a specific flight
    public static ArrayList<Booking> getBookingsByFlight(String flightId) {

        ArrayList<Booking> flightBookings = new ArrayList<>();

        for (Booking booking : bookingList) {

            if (booking.getFlightId().equalsIgnoreCase(flightId)) {
                flightBookings.add(booking);
            }
        }

        return flightBookings;
    }
}
