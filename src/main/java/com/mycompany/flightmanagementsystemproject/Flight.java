/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.flightmanagementsystemproject;

/**
 *
 * @AbdallahAbdalsalam
 */
import java.io.Serializable; //for files input and output

public class Flight implements Serializable{
    private String flightId,flightNumber,source,destination,departureDate,departureTime,arrivalDate, arrivalTime,aircraftId;
    private FlightStatus flightStatus;
    private double flightDuration;
//the Enum we created

    public Flight(String flightId, String flightNumber,String source, String destination,String departureDate, String departureTime,String arrivalDate,String arrivalTime,String aircraftId, FlightStatus flightStatus,double flightDuration){
        this.flightId = flightId;
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalDate = arrivalDate;
        this.arrivalTime = arrivalTime;
        this.aircraftId = aircraftId;
        this.flightStatus = flightStatus;
        this.flightDuration = flightDuration;
    }

    //Setters and getters for everything because we will use them in different classes and locations i used netbeans quick getters and setters creator
    public String getFlightId(){
        return flightId;
    }

    public String getFlightNumber(){
        return flightNumber;
    }

    public String getSourceAirport(){
        return source;
    }

    public String getDestinationAirport(){
        return destination;
    }

    public String getDepartureDate(){
        return departureDate;
    }

    public String getDepartureTime(){
        return departureTime;
    }

    public String getArrivalDate(){
        return arrivalDate;
    }

    public String getArrivalTime(){
        return arrivalTime;
    }

    public String getAircraftId(){
        return aircraftId;
    }

    public FlightStatus getFlightStatus(){
        return flightStatus;
    }

    public void setFlightNumber(String flightNumber){
        this.flightNumber = flightNumber;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDepartureDate(String departureDate){
        this.departureDate = departureDate;
    }

    public void setDepartureTime(String departureTime){
        this.departureTime = departureTime;
    }

    public void setArrivalDate(String arrivalDate){
        this.arrivalDate = arrivalDate;
    }

    public void setArrivalTime(String arrivalTime){
        this.arrivalTime = arrivalTime;
    }

    public void setAircraftId(String aircraftId){
        this.aircraftId = aircraftId;
    }

    public void setFlightStatus(FlightStatus flightStatus){
        this.flightStatus = flightStatus;
    }
    public double getFlightDuration(){
    return flightDuration;
}

public void setFlightDuration(double flightDuration){
    this.flightDuration = flightDuration;
}

}
