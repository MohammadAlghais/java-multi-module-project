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
public class Maintenance implements Serializable {
    
    private String maintenanceId;
    private String aircraftId;
    private String maintenanceDate;
    private String description;

   
    public Maintenance(String maintenanceId,String aircraftId,String maintenanceDate,String description){
        this.maintenanceId = maintenanceId;
        this.aircraftId = aircraftId;
        this.maintenanceDate = maintenanceDate;
        this.description = description;
        
    }

    
    
    
    
    public String getMaintenanceId() {
        return maintenanceId;
    }

    public void setMaintenanceId(String maintenanceId) {
        this.maintenanceId = maintenanceId;
    }

    public String getAircraftId() {
        return aircraftId;
    }

    public void setAircraftId(String aircraftId) {
        this.aircraftId = aircraftId;
    }

    public String getMaintenanceDate() {
        return maintenanceDate;
    }

    public void setMaintenanceDate(String maintenanceDate) {
        this.maintenanceDate = maintenanceDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {

        return maintenanceId + " " + aircraftId + " " + maintenanceDate + " " + description;

    }
    
    
}
