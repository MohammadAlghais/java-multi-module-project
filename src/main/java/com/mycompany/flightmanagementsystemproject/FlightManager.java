/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.flightmanagementsystemproject;

/**
 *
 * @AbdallahAbdalalam
 */

import java.util.ArrayList;

public class FlightManager{
    private ArrayList<Flight> flights = new ArrayList<>();

    public ArrayList<Flight> getFlights(){ //return the list 
        return flights;
    }
    public void setFlights(ArrayList<Flight> flights){
    this.flights = flights;
 }
    public boolean addFlight(Flight flight){
        for (Flight f : flights){
            if (f.getFlightId().equalsIgnoreCase(flight.getFlightId())){ //to check flight id because if it duplicates then something is false
                return false;
            }
        }
        flights.add(flight); //if no dup is found then create
        return true;
    }

    public Flight searchFlightById(String flightId){
        for (Flight f : flights){
            if (f.getFlightId().equalsIgnoreCase(flightId)){
                return f; //has been found retrurn the flight info
            }
        }
        return null; //notfound
    }

    //everything that has a seqarch works the same, where it will look at the created flight (object) and comepare it with the arrayList if found return the object with the info, if not return NOTHING
    public Flight searchFlightByNumber(String flightNumber) {
        for (Flight f : flights){
            if (f.getFlightNumber().equalsIgnoreCase(flightNumber)){
                return f;
            }
        }
        return null;
    }
    public Flight searchFlightBySource(String source){
        for (Flight f : flights){
            if (f.getSourceAirport().equalsIgnoreCase(source)){
                return f;
            }
        }
        return null;
    }

    public Flight searchFlightByDestination(String destination){
        for (Flight f : flights){
            if (f.getDestinationAirport().equalsIgnoreCase(destination))
            {
                return f;
            }
        }

        return null;
    }

    public Flight searchFlightByDate(String departureDate){
        for (Flight f : flights)
        {
            if (f.getDepartureDate().equalsIgnoreCase(departureDate)){
                return f;
            }
        }
        return null;
    }

    public Flight searchFlightByStatus(FlightStatus status){
        for (Flight f : flights) {
            if (f.getFlightStatus() == status) //it will check the methode of flightStatus to see
            {
                return f;
            }
        }
        return null;
    }
    public boolean deleteFlight(String flightId) {
        Flight flight = searchFlightById(flightId);

        if (flight != null) //as it says if flight is not empty then remove it from arrayList
        {
            flights.remove(flight);
            return true;
        }
        return false;
    }

    //here we use the enum as a methode to make a num of total status of  flights 
    public int countFlightsByStatus(FlightStatus status) {
        int count = 0;

        for (Flight f : flights){
            if (f.getFlightStatus() == status) { //if the flight status is the same as the ones in enum add to the counter (will display later)
                count++;
            }
        }
        return count;
    }
}