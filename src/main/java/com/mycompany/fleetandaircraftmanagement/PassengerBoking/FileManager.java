/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fleetandaircraftmanagement;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
/**
 *
 * @author Hamod
 */
public class FileManager {
    
    
    public static void writeAircraftFile(ArrayList<Aircraft> aircraftList){

        
        try {

            FileOutputStream fileOut =new FileOutputStream("aircraft.dat");

            ObjectOutputStream out =new ObjectOutputStream(fileOut);

            out.writeObject(aircraftList);

            out.close();
            fileOut.close();

            System.out.println("Aircraft file saved successfully.");

        } catch (Exception e){

            System.out.println("Error writing aircraft file.");
            
        }
    }

    
    
    public static ArrayList<Aircraft> readAircraftFile(){

        
        ArrayList<Aircraft> aircraftList =new ArrayList<>();

        try {

            FileInputStream fileIn = new FileInputStream("aircraft.dat");

            ObjectInputStream in =new ObjectInputStream(fileIn);

            aircraftList =(ArrayList<Aircraft>) in.readObject();

            in.close();
            fileIn.close();

            System.out.println("Aircraft file loaded successfully.");

        } catch (Exception e) {

            System.out.println("Error reading aircraft file.");
        }
        return aircraftList;
    }

    
    
    public static void writeMaintenanceFile(ArrayList<Maintenance> maintenanceList){

        try {

            FileOutputStream fileOut =new FileOutputStream("maintenance.dat");

            ObjectOutputStream out = new ObjectOutputStream(fileOut);

            out.writeObject(maintenanceList);

            out.close();
            fileOut.close();

            System.out.println("Maintenance file saved successfully.");

        }catch (Exception e){

            System.out.println("Error writing maintenance file.");
        }
    }

    
    
    
    
    public static ArrayList<Maintenance> readMaintenanceFile() {

        ArrayList<Maintenance> maintenanceList = new ArrayList<>();

        try {

            FileInputStream fileIn = new FileInputStream("maintenance.dat");

            ObjectInputStream in =new ObjectInputStream(fileIn);

            maintenanceList =(ArrayList<Maintenance>) in.readObject();

            in.close();
            fileIn.close();

            System.out.println( "Maintenance file loaded successfully.");

            
        } catch (Exception e){

            System.out.println("Error reading maintenance file.");

        }

        return maintenanceList;

    }
    public static void writeBookingFile(ArrayList<Booking> bookingList){

    try 
    {
        FileOutputStream fileOut = new FileOutputStream("booking.dat");
        ObjectOutputStream out = new ObjectOutputStream(fileOut);
        out.writeObject(bookingList);
        out.close();
        fileOut.close();
        System.out.println("Booking file saved successfully");

    } catch (Exception e)
    {
        System.out.println("Error writing booking file");
      }
   }
   
    public static ArrayList<Booking> readBookingFile(){

    ArrayList<Booking> bookingList = new ArrayList<>();

    try {

        FileInputStream fileIn = new FileInputStream("booking.dat");
        ObjectInputStream in = new ObjectInputStream(fileIn);
        bookingList = (ArrayList<Booking>) in.readObject();
        in.close();
        fileIn.close();

        System.out.println("Booking file loaded successfully");

    } catch (Exception e){
        System.out.println("Error reading booking file");
    }
     return bookingList;
   }
}
