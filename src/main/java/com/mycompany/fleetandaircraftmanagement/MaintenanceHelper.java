/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fleetandaircraftmanagement;

import java.util.ArrayList;

/**
 *
 * @author Hamod
 */
public class MaintenanceHelper {

    
    public static ArrayList<Maintenance> maintenanceList = new ArrayList<>();

    
    public static boolean addMaintenance(Maintenance maintenance) {

        
        if (searchMaintenanceById(maintenance.getMaintenanceId()) != null){
            return false;
        }

        
        if (AircraftHelper.searchAircraftById(maintenance.getAircraftId()) == null){

            return false;
        }

        maintenanceList.add(maintenance);

        AircraftHelper.updateAircraftStatus(maintenance.getAircraftId(),AircraftStatus.IN_MAINTENANCE);

        return true;
    }

    
    
    public static Maintenance searchMaintenanceById(String maintenanceId) {

        for (Maintenance maintenance:maintenanceList) {

            if (maintenance.getMaintenanceId().equalsIgnoreCase(maintenanceId)) {

                return maintenance;
            }
        }

        return null;
    }

    
    
    
    public static ArrayList<Maintenance> searchMaintenanceByAircraftId(String aircraftId) {

        ArrayList<Maintenance> result =new ArrayList<>();

        for (Maintenance maintenance: maintenanceList) {

            if (maintenance.getAircraftId().equalsIgnoreCase(aircraftId)) {

                result.add(maintenance);
            }
        }

        return result;
    }

    
    
    public static ArrayList<Maintenance> searchMaintenanceByDate(String maintenanceDate) {

        ArrayList<Maintenance> result = new ArrayList<>();

        for (Maintenance maintenance : maintenanceList) {

            if (maintenance.getMaintenanceDate().equalsIgnoreCase(maintenanceDate)) {

                result.add(maintenance);
            }
        }
        return result;
    }

    
    
    
    
    public static ArrayList<Maintenance> searchMaintenanceByAircraftStatus(AircraftStatus status) {

        ArrayList<Maintenance> result = new ArrayList<>();

        
        for (Maintenance maintenance : maintenanceList) {

            Aircraft aircraft = AircraftHelper.searchAircraftById(maintenance.getAircraftId());

            if (aircraft != null&& aircraft.getStatus() == status) {

                result.add(maintenance);
            }
            
        }

        return result;
    }

    
    
    
    
    
    public static boolean updateMaintenance(String maintenanceId,String aircraftId,String maintenanceDate,String description) {

        Maintenance maintenance =searchMaintenanceById(maintenanceId);

        if (maintenance == null) {
            return false;
        }

        
        if (AircraftHelper.searchAircraftById(aircraftId) == null) {
            return false;
        }

        
        maintenance.setAircraftId(aircraftId);
        maintenance.setMaintenanceDate(maintenanceDate);
        maintenance.setDescription(description);

        return true;
    }

    
    
    
    public static boolean deleteMaintenance(String maintenanceId){

        Maintenance maintenance = searchMaintenanceById(maintenanceId);

        if (maintenance == null) {
            return false;
        }

        maintenanceList.remove(maintenance);

        return true;
    }

    
    public static ArrayList<Maintenance> getAllMaintenance() {

        return maintenanceList;
    }

    
    public static int getTotalMaintenance() {

        return maintenanceList.size();
    }
}
