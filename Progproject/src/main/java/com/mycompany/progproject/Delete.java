/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progproject;

import java.util.Scanner;

/**
 *
 * @author Fentsey Oliphant
 */
public class Delete {
    
    public static Scanner scanner = new Scanner(System.in);

    public static void deletePatient() {
        if (Hospital.answer == 4) {
            System.out.print("which patient would you like to delete,enter patient Id: ");
            int target = scanner.nextInt();
            scanner.nextLine();
            // Im going to search for the id
            Boolean isFound = false;
            for (int y = 0; y < Hospital.patientId.size(); y++) {
                if (Hospital.patientId.get(y) == target) {
                    isFound = true;
                    // since the system has to delete and discharge i thought i would add them together. so here i want to give you the options
                    System.out.println("1.Would you like to discharge the Patient?");
                    System.out.println("2.Would you like to delete the patient");
                    int choice = scanner.nextInt();
                    
                    scanner.nextInt();
                    
                    if (choice == 1)
                    {
                        dischargePatient(target);
                    } else if (choice == 2) {
                        dischargePatient(target); // discharge first and then delete
                    } // now the deleting part (Gemini)
                    Hospital.patientId.remove(y);
                    Hospital.firstName.remove(y);
                    Hospital.lastName.remove(y);
                    Hospital.age.remove(y);
                    Hospital.gender.remove(y);
                    Hospital.medicalcondition.remove(y);
                    Hospital.category.remove(y);
                    
                    System.out.print("Patient Id has been deleted");
                    break;
                }
            }
            
            if (!isFound)
            {
                System.out.print("Patient Id not in system");
                System.out.println();
            }
        }
    }
    
    public static void dischargePatient(int target)
    {
        boolean bedFound = false;
        // now aim going to search through the array
        for (int h = 0; h < 4; h++)
        {
            for (int e = 0; e < 5; e++)
            {
                if (Hospital.beds[h][e] == target)
                {
                    Hospital.beds[h][e] = 0;
                    System.out.println("Patient Id:" + target + " is Discharged from ward " + (h+1) + " Bed" + (e + 1));
                    bedFound = true;
                    break;
                }
                if (!bedFound)
                {
                    System.out.println("Patient" + target + "not in the system.");
                }
            }
        }
    }
}
    

