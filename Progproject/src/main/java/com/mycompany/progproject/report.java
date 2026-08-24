/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progproject;

/**
 *
 * @author Fentsey Oliphant
 */

public class report {
    
    // in this method ill be displaying the reports 
    public static void detailReport()
    {
         if (Hospital.answer == 4)
         {
             
         
        //here is where im declaring the variables that i will later be displaying
        int totalPatients = Hospital.patientId.size();
        int occupiedBeds = 0;
        int totalBeds = 20;
        
        for (int l = 0; l < 4; l++)
        {
            for (int a = 0; a < 5; a++)
            {
                if (Hospital.beds[l][a] != 0)
                {
                    occupiedBeds++;
                }
            }
        }
       // calculating the occupancy %
       double occupancy = ( occupiedBeds /totalBeds)* 100;
       
       System.out.print("Total Registered patients: " + totalPatients);
       System.out.print("Total occupied beds: " + occupiedBeds);
       System.out.print("Ward occupany rate: "+ occupancy);
    }
}
}
