/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fleetandaircraftmanagement;

import java.io.Serializable;

/**
 *
 * @author Hamod
 */
public class Aircraft implements Serializable{
    
    private String aircraftId;
    private String aircraftModel;
    private String manufacturer;
    private int capacity;
    private AircraftStatus status;
    private double totalFlyingHours;

    public Aircraft(String aircraftId,String aircraftModel,String manufacturer,int capacity,AircraftStatus status,double totalFlyingHours){
       
        this.aircraftId = aircraftId;
        this.aircraftModel = aircraftModel;
        this.manufacturer = manufacturer;
        this.capacity = capacity;
        this.status = status;
        this.totalFlyingHours = totalFlyingHours;
    }

    
    
    public String getAircraftId() {
        return aircraftId;
    }

    public void setAircraftId(String aircraftId) {
        this.aircraftId = aircraftId;
    }

    public String getAircraftModel() {
        return aircraftModel;
    }

    public void setAircraftModel(String aircraftModel) {
        this.aircraftModel = aircraftModel;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public AircraftStatus getStatus() {
        return status;
    }

    public void setStatus(AircraftStatus status) {
        this.status = status;
    }

    public double getTotalFlyingHours() {
        return totalFlyingHours;
    }

    public void setTotalFlyingHours(double totalFlyingHours) {
        this.totalFlyingHours = totalFlyingHours;
    }

    @Override
    public String toString(){

        return aircraftId + " " + aircraftModel + " " + manufacturer + " " + capacity + " " + status + " " + totalFlyingHours;

    }
    
}
