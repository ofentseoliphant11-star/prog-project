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
public class Search {
      public static int answer;
public static Scanner scanner = new Scanner(System.in);

public static void SearchPatient()
{
    // after you press 2 at the menu, you are going to come here
    if (Hospital.answer == 2)
    {
        System.out.print("Which patient would you like to see, enter Patient Id: ");
        // this is the part that going to search for the values you put in {Bro code}
        int target = scanner.nextInt();
        boolean isFound = false;

        for (int e = 0; e < Hospital.patientId.size(); e++)
        {
            if (target == Hospital.patientId.get(e))
            {
                System.out.println("Patient ID: " + e);
                isFound = true;
                break;
            }
        }
        if (!isFound)
        {
            System.out.println("Patient not found");
        }
    }
}

  
}
