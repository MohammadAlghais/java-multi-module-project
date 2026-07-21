/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.flightmanagementsystemproject;

/**
 *
 * @AbdallahAbdalsalam
 */

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class FlightFileHandler{
    private String fileName = "flights.txt"; //name of the file

    public void saveFlights(ArrayList<Flight> flights){ //save the flights from the arraylist
        try{
            FileOutputStream file = new FileOutputStream(fileName); //asked for help in creating files from llm and told me that object outputstream is good
            ObjectOutputStream output = new ObjectOutputStream(file);
            
            output.writeObject(flights); //saves all the objects rather than one by one

            output.close();
            file.close();
        }
        catch (Exception e) { 
            System.out.println("Error saving flights.");
        }
    }
    public ArrayList<Flight> loadFlights(){ //load the flights from the array list
        ArrayList<Flight> flights = new ArrayList<>();
        
        try //for exception handling (because the dr kashif will try to outsmart this system)
{
            FileInputStream file = new FileInputStream(fileName) ; //to read the file rather thwan write in it
            ObjectInputStream input =  new ObjectInputStream(file);

            flights = (ArrayList<Flight>) input.readObject(); //reads flights from arraylist in the file
            
            input.close();
            file.close();
        }
        catch (Exception e){
            System.out.println("No saved flights found.");
        }
        return flights;
    }
}