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
public class AircraftHelper {

    public static ArrayList<Aircraft> aircraftList = new ArrayList<>();

    public static boolean addAircraft(Aircraft aircraft){

        if (searchAircraftById(aircraft.getAircraftId()) !=null) {
            return false;
        }

        aircraftList.add(aircraft);

        return true;
    }

    public static Aircraft searchAircraftById(String aircraftId){

        for (Aircraft aircraft : aircraftList){

            if (aircraft.getAircraftId().equalsIgnoreCase(aircraftId)){

                return aircraft;
            }
        }
        return null;
    }

    public static ArrayList<Aircraft> searchAircraftByModel(String model) {

        ArrayList<Aircraft> result = new ArrayList<>();

        for (Aircraft aircraft : aircraftList){

            if (aircraft.getAircraftModel().equalsIgnoreCase(model)){

                result.add(aircraft);
            }
        }
        return result;
    }

    
    public static ArrayList<Aircraft> searchAircraftByManufacturer(String manufacturer) {

        ArrayList<Aircraft> result = new ArrayList<>();

        for(Aircraft aircraft : aircraftList) {

            if(aircraft.getManufacturer().equalsIgnoreCase(manufacturer)) {

                result.add(aircraft);
            }
        }

        return result;
    }

    
    public static ArrayList<Aircraft> searchAircraftByStatus(AircraftStatus status) {

        ArrayList<Aircraft> result = new ArrayList<>();

        for(Aircraft aircraft:aircraftList){

            if(aircraft.getStatus()==status){

                result.add(aircraft);
            }
        }

        return result;
    }

    
    
    public static boolean updateAircraft(String aircraftId,String aircraftModel,String manufacturer,int capacity,AircraftStatus status,double totalFlyingHours){

        Aircraft aircraft = searchAircraftById(aircraftId);

        if(aircraft==null)
        {
            return false;
        }

        aircraft.setAircraftModel(aircraftModel);
        aircraft.setManufacturer(manufacturer);
        aircraft.setCapacity(capacity);
        aircraft.setStatus(status);
        aircraft.setTotalFlyingHours(totalFlyingHours);

        return true;
        
    }

    public static boolean updateAircraftStatus(String aircraftId,AircraftStatus status){

        Aircraft aircraft=searchAircraftById(aircraftId);

        if(aircraft== null) 
        {
            
            return false;
        }

        aircraft.setStatus(status);

        return true;
    }

    public static boolean deleteAircraft(String aircraftId){

        Aircraft aircraft = searchAircraftById(aircraftId);

        if (aircraft == null) 
        {
            return false;
        }

        aircraftList.remove(aircraft);

        return true;
    }

    
    
    public static ArrayList<Aircraft> getAllAircraft(){

        return aircraftList;
    }

    public static int getTotalAircraft(){

        return aircraftList.size();
    }

    public static int getAircraftCountByStatus(AircraftStatus status) {

        int count=0;

        for(Aircraft aircraft : aircraftList) {

            if(aircraft.getStatus() == status) {
                
                count++;
                
            }
        }

        return count;
    }
}
