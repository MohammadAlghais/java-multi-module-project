package com.mycompany.fleetandaircraftmanagement;

import java.io.Serializable;

public class Flight implements Serializable {

    private String flightId;
    private String destination;
    private String flightDate;
    private String flightTime;
    private String crewName;

    public Flight(String flightId, String destination, String flightDate, String flightTime,String crewName) {

        this.flightId = flightId;
        this.destination = destination;
        this.flightDate = flightDate;
        this.flightTime = flightTime;
        // This variable for module 4
        this.crewName = crewName;
    }

    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getFlightDate() {
        return flightDate;
    }

    public void setFlightDate(String flightDate) {
        this.flightDate = flightDate;
    }

    public String getFlightTime() {
        return flightTime;
    }

    public void setFlightTime(String flightTime) {
        this.flightTime = flightTime;
    }

    public String getCrewName() {
        return crewName;
    }

    public void setCrewName(String crewName) {
        this.crewName = crewName;
    }

    @Override
    public String toString() {
        return flightId + " - " + destination
                + " - " + flightDate
                + " - " + flightTime
                + " - Crew: " + crewName;
    }
}
