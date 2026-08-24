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
public class updatingExistingPatient {
    public static Scanner scanner = new Scanner(System.in);
    //updating patients in arrays
    public static void Renew(){
        if(Hospital.answer == 3){
            
              System.out.println("Which Patient ID are you fixing?");
                    int target = scanner.nextInt();
                    scanner.nextLine();
                    boolean isFound = false;
                    for(int n = 0;n < Hospital.patientId.size();n++)
                        if (Hospital.patientId.get(n)== target)
                        { isFound = true;
                        System.out.println("Patient ID is found");
                        
                        System.out.println("Enter new First Name");
                        Hospital.firstName.set(n, scanner.nextLine());
                        
                        System.out.println("Enter Last Name:");
                        Hospital.lastName.set(n, scanner.nextLine());
                        
                        System.out.println("Enter age:");
                        Hospital.age.set(n, scanner.nextInt());
                        scanner.nextLine();
                        
                        System.out.println("Enter Gender:");
                        Hospital.gender.set(n, scanner.nextLine());
                        
                        System.out.println("Enter Medical condition:");
                        Hospital.medicalcondition.set(n, scanner.nextLine());
                     
                        System.out.println("They are inpatient, outpatient, emergency:");
                        Hospital.category.set(n, scanner.nextLine());
                        break;
                         }
                    if(!isFound)
                    {
                    System.out.println("Patient ID not found");
                    System.out.println();
                    }
        }
    }
    
}
